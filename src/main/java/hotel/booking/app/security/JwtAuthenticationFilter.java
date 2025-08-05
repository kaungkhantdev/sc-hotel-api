package hotel.booking.app.security;

import hotel.booking.app.service.CustomUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Value("${security.public.paths}")
    private String[] publicPaths;

    private void sendErrorResponse(HttpServletResponse response, String message) throws IOException {
        String errorMsg = String.format("{\"status\": \"error\", \"message\": \"%s\"}", message);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter().write(errorMsg);
    }

    private boolean isPublicPath(String path) {
        // Convert the public paths array to a list for easier checking
        List<String> publicPathsList = Arrays.asList(publicPaths);

        for (String pattern : publicPathsList) {
            // Convert the ** wildcard to .* in regular expression
            String regex = pattern.replace("**", ".*");
            regex = regex.replace("/", "\\/");  // Escape slashes for regex

            if (Pattern.matches(regex, path)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Extract JWT token from either Authorization header (Bearer token) or from cookies
     */
    private String extractToken(HttpServletRequest request) {
        // First, try to get token from Authorization header
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }

        // If no Bearer token, try to get from cookies
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("access_token".equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }

        return null;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        String token = null;
        String username = null;

        // Skip authentication check for public routes
        String requestUri = request.getRequestURI();
        if (isPublicPath(requestUri)) {
            filterChain.doFilter(request, response);  // Let the request pass through
            return;
        }

        // Extract token from either Authorization header or cookies
        token = extractToken(request);

        // If no token found in either location, send error
        if (token == null) {
            sendErrorResponse(response, "Authentication token is missing");
            return;
        }

        // Validate and extract username from token
        try {
            username = tokenProvider.getUserFromJWT(token);
        } catch (Exception ex) {
            logger.warn("Invalid JWT token: " + ex.getMessage());
            sendErrorResponse(response, "Invalid authentication token");
            return;
        }

        // If username is valid and no authentication is set, proceed with authentication
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);
            if (tokenProvider.validateToken(token)) {
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(auth);
            } else {
                sendErrorResponse(response, "Bearer token is missing or invalid");
                return;
            }
        }
        filterChain.doFilter(request, response);
    }
}

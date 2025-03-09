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

        // If route is not public, proceed with token validation
        if (header == null || !header.startsWith("Bearer ")) {
            sendErrorResponse(response, "Bearer token is missing or invalid");
            return;
        }

        if (header != null && header.startsWith("Bearer ")) {
            token = header.substring(7);
            try {
                username = tokenProvider.getUserFromJWT(token);
            } catch (Exception ex) {
                // Log exception if needed
                logger.warn("JWT Token does not begin with Bearer String");
                sendErrorResponse(response, "Bearer token is missing or invalid");
                return;
            }
        }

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

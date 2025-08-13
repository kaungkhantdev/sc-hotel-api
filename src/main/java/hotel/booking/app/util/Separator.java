package hotel.booking.app.util;

import org.springframework.stereotype.Component;

@Component
public class Separator {
    public EmailParts separateEmail(String email) {
        if ( email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }

        String[] parts = email.split("@");
        if (parts.length == 2) {
            String username = parts[0];
            String domain = parts[1];
            return new EmailParts(username, domain);
        }

        throw new IllegalArgumentException("Invalid email format");
    }

    public static class EmailParts {
        private final String userName;
        private final String domain;

        public EmailParts(String userName, String domain) {
            this.userName = userName;
            this.domain = domain;
        }

        public String getUserName() {
            return userName;
        }

        public String getDomain() {
            return domain;
        }

        public String getFullDomain() {
            return "@" + domain;
        }

        @Override
        public String toString() {
            return "EmailParts{username='" + userName + "', domain='" + domain + "'}";
        }
    }
}

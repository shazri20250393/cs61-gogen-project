package lk.gogen.backend.user;

public class User {


        private String userId;
        private String fullName;
        private String email;
        private String passwordHash;
        private Language preferredLanguage;

        public User(String userId, String fullName,
                    String email, String passwordHash,
                    Language preferredLanguage) {

            this.userId = userId;
            this.fullName = fullName;
            this.email = email;
            this.passwordHash = passwordHash;
            this.preferredLanguage = preferredLanguage;
        }

        public void selectLanguage(Language language) {
            this.preferredLanguage = language;
        }

        public String getUserId() {
            return userId;
        }

        public String getFullName() {
            return fullName;
        }

        public String getEmail() {
            return email;
        }

        public String getPasswordHash() {
            return passwordHash;
        }

        public Language getPreferredLanguage() {
            return preferredLanguage;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }






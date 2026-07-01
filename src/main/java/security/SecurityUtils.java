package security;

/**
 * Utility class for security operations
 */
public class SecurityUtils {

    /**
     * Encrypt sensitive data (placeholder implementation)
     */
    public static String encrypt(String data) {
        // Implement encryption logic here
        return data;
    }

    /**
     * Decrypt sensitive data (placeholder implementation)
     */
    public static String decrypt(String encryptedData) {
        // Implement decryption logic here
        return encryptedData;
    }

    /**
     * Hash password
     */
    public static String hashPassword(String password) {
        return java.util.Base64.getEncoder().encodeToString(password.getBytes());
    }

    /**
     * Verify password
     */
    public static boolean verifyPassword(String password, String hashedPassword) {
        String hashedInput = hashPassword(password);
        return hashedInput.equals(hashedPassword);
    }

    /**
     * Generate secure random token
     */
    public static String generateSecureToken() {
        return java.util.UUID.randomUUID().toString();
    }

    /**
     * Check if string is null or empty
     */
    public static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }

    /**
     * Sanitize input to prevent injection attacks
     */
    public static String sanitizeInput(String input) {
        if (input == null) {
            return null;
        }
        return input.replaceAll("[^a-zA-Z0-9]", "");
    }
}


package api;

/**
 * Utility class for API operations
 */
public class ApiUtils {

    /**
     * Construct query parameters from map
     */
    public static String buildQueryString(java.util.Map<String, String> params) {
        StringBuilder queryString = new StringBuilder();
        params.forEach((key, value) -> {
            if (queryString.length() > 0) {
                queryString.append("&");
            }
            queryString.append(key).append("=").append(value);
        });
        return queryString.toString();
    }

    /**
     * Parse response status code
     */
    public static boolean isSuccessStatusCode(int statusCode) {
        return statusCode >= 200 && statusCode < 300;
    }

    /**
     * Parse response status code for redirect
     */
    public static boolean isRedirectStatusCode(int statusCode) {
        return statusCode >= 300 && statusCode < 400;
    }

    /**
     * Parse response status code for client error
     */
    public static boolean isClientErrorStatusCode(int statusCode) {
        return statusCode >= 400 && statusCode < 500;
    }

    /**
     * Parse response status code for server error
     */
    public static boolean isServerErrorStatusCode(int statusCode) {
        return statusCode >= 500 && statusCode < 600;
    }

    /**
     * Validate HTTP method
     */
    public static boolean isValidHttpMethod(String method) {
        return method.matches("^(GET|POST|PUT|DELETE|PATCH|HEAD|OPTIONS)$");
    }

    /**
     * Validate URL
     */
    public static boolean isValidURL(String url) {
        try {
            new java.net.URL(url);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}


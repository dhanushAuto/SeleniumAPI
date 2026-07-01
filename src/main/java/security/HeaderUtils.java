package security;

import org.openqa.selenium.WebDriver;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for HTTP header operations
 */
public class HeaderUtils {

    private WebDriver driver;
    private Map<String, String> headers;

    public HeaderUtils(WebDriver driver) {
        this.driver = driver;
        this.headers = new HashMap<>();
    }

    public void addHeader(String name, String value) {
        headers.put(name, value);
    }

    public void removeHeader(String name) {
        headers.remove(name);
    }

    public String getHeader(String name) {
        return headers.get(name);
    }

    public Map<String, String> getAllHeaders() {
        return new HashMap<>(headers);
    }

    public void clearAllHeaders() {
        headers.clear();
    }

    public void setContentType(String contentType) {
        addHeader("Content-Type", contentType);
    }

    public void setAuthorization(String token) {
        addHeader("Authorization", "Bearer " + token);
    }

    public void setUserAgent(String userAgent) {
        addHeader("User-Agent", userAgent);
    }

    public void setReferer(String referer) {
        addHeader("Referer", referer);
    }

    public void printAllHeaders() {
        headers.forEach((key, value) -> 
            System.out.println("Header: " + key + " = " + value)
        );
    }
}


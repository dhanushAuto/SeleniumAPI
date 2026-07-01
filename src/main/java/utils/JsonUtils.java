package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

/**
 * Utility class for JSON operations
 */
public class JsonUtils {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Convert object to JSON string
     */
    public static String toJsonString(Object object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (Exception e) {
            throw new RuntimeException("Error converting object to JSON: " + e.getMessage());
        }
    }

    /**
     * Convert JSON string to object
     */
    public static <T> T fromJsonString(String jsonString, Class<T> valueType) {
        try {
            return objectMapper.readValue(jsonString, valueType);
        } catch (Exception e) {
            throw new RuntimeException("Error converting JSON to object: " + e.getMessage());
        }
    }

    /**
     * Convert JSON string to map
     */
    public static Map<String, Object> jsonToMap(String jsonString) {
        try {
            return objectMapper.readValue(jsonString, Map.class);
        } catch (Exception e) {
            throw new RuntimeException("Error converting JSON to map: " + e.getMessage());
        }
    }

    /**
     * Convert map to JSON string
     */
    public static String mapToJson(Map<String, Object> map) {
        try {
            return objectMapper.writeValueAsString(map);
        } catch (Exception e) {
            throw new RuntimeException("Error converting map to JSON: " + e.getMessage());
        }
    }

    /**
     * Pretty print JSON
     */
    public static String prettyPrintJson(String jsonString) {
        try {
            Object json = objectMapper.readValue(jsonString, Object.class);
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(json);
        } catch (Exception e) {
            throw new RuntimeException("Error pretty printing JSON: " + e.getMessage());
        }
    }

    /**
     * Validate JSON string
     */
    public static boolean isValidJson(String jsonString) {
        try {
            objectMapper.readValue(jsonString, Object.class);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}


package report;

/**
 * Utility class for test reporting
 */
public class ReportManager {

    private static ReportManager instance;
    private StringBuilder reportContent;

    private ReportManager() {
        reportContent = new StringBuilder();
    }

    public static ReportManager getInstance() {
        if (instance == null) {
            instance = new ReportManager();
        }
        return instance;
    }

    public void startTest(String testName) {
        reportContent.append("\n========== TEST: ").append(testName).append(" ==========\n");
    }

    public void endTest(String status) {
        reportContent.append("Status: ").append(status).append("\n");
    }

    public void addStep(String stepName) {
        reportContent.append("\nStep: ").append(stepName).append("\n");
    }

    public void addStepResult(String result, String details) {
        reportContent.append("Result: ").append(result).append("\n");
        if (details != null && !details.isEmpty()) {
            reportContent.append("Details: ").append(details).append("\n");
        }
    }

    public void addScreenshot(String screenshotPath) {
        reportContent.append("Screenshot: ").append(screenshotPath).append("\n");
    }

    public void addError(String error) {
        reportContent.append("Error: ").append(error).append("\n");
    }

    public void addAssertion(String assertion, String result) {
        reportContent.append("Assertion: ").append(assertion).append(" - ").append(result).append("\n");
    }

    public String getReport() {
        return reportContent.toString();
    }

    public void generateReport(String fileName) {
        try {
            java.io.File outFile = new java.io.File(fileName);
            java.io.File parent = outFile.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            try (java.io.FileWriter writer = new java.io.FileWriter(outFile)) {
                writer.write(reportContent.toString());
            }
            System.out.println("Report generated: " + outFile.getAbsolutePath());
        } catch (java.io.IOException e) {
            System.err.println("Error generating report: " + e.getMessage());
        }
    }

    public void clearReport() {
        reportContent = new StringBuilder();
    }
}


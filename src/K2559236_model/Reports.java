package K2559236_model;

public class Reports {
    private String reportType;
    private String[][] data;

    public Reports(String reportType, String[][] data) {
        this.reportType = reportType;
        this.data = data;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public String[][] getData() {
        return data;
    }

    public void setData(String[][] data) {
        this.data = data;
    }
}


abstract class ReportGenerator {
    String title;

    ReportGenerator(String title) {
        this.title = title;
    }

    
    abstract void generateContent();

    
    void openFile() {
        System.out.println("Opening " + getClass().getSimpleName().replace("Report", "") + " file.");
    }

    void writeContent() {
        System.out.println("Writing content to " + getClass().getSimpleName().replace("Report", "") + " file.");
    }

    void saveFile() {
        System.out.println("Saving " + getClass().getSimpleName().replace("Report", "") + " file.");
    }

    void generateReport() {
        openFile();
        generateContent();
        writeContent();
        saveFile();
    }
}


class PDFReport extends ReportGenerator {
    String blockText;

    PDFReport(String title, String blockText) {
        super(title);
        this.blockText = blockText;
    }

    @Override
    void generateContent() {
        System.out.println("Generating PDF content with block text.");
    }
}


class ExcelReport extends ReportGenerator {
    String[][] tabularData;

    ExcelReport(String title, String[][] tabularData) {
        super(title);
        this.tabularData = tabularData;
    }

    @Override
    void generateContent() {
        System.out.println("Generating Excel content with tabular data.");
    }
}


class HTMLReport extends ReportGenerator {
    String markupContent;

    HTMLReport(String title, String markupContent) {
        super(title);
        this.markupContent = markupContent;
    }

    @Override
    void generateContent() {
        System.out.println("Generating HTML content with markup.");
    }
}

// Main class to test
public class ReportTest {
    public static void main(String[] args) {
    
        ReportGenerator pdf = new PDFReport("Sample Report", "This is a sample block text.");
        pdf.generateReport();

        
        String[][] data = {{"Name", "Age"}, {"John", "30"}, {"Jane", "25"}};
        ReportGenerator excel = new ExcelReport("Sample Report", data);
        excel.generateReport();

        ReportGenerator html = new HTMLReport("Sample Report", "<h1>Sample Report</h1><p>This is a sample report.</p>");
        html.generateReport();
    }
}

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

class Logger {
    private static Logger instance;
    private BufferedWriter writer;
    private String fileName = "log.txt";

    private Logger() {
        openFile();
    }

    public static Logger getInstance() {
        if (instance == null) instance = new Logger();
        return instance;
    }

    private void openFile() {
        try {
            writer = new BufferedWriter(new FileWriter(fileName, true));
        } catch (IOException e) {
            System.out.println("Cannot open file: " + fileName);
        }
    }

    public void setFileName(String name) {
        try {
            if (writer != null) writer.close();
        } catch (IOException e) {
            System.out.println("Error closing file");
        }
        fileName = name;
        openFile();
    }

    public void write(String msg) {
        try {
            if (writer != null) {
                writer.write(msg);
                writer.newLine();
                writer.flush();
            }
        } catch (IOException e) {
            System.out.println("Write error");
        }
    }

    public void close() {
        try {
            if (writer != null) writer.close();
        } catch (IOException e) {
            System.out.println("Close error");
        }
    }
}

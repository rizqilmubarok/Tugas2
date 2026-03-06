import java.io.*;
import javax.swing.*;

public class JavaInputStream {

    public static void main(String args[]) {

        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            try {
                InputStream fileInput = new FileInputStream(file);

                int data = fileInput.read();

                while (data != -1) {
                    System.out.write(data);
                    data = fileInput.read();
                }

                fileInput.close();
            }
            catch (IOException ioe) {
                System.err.println("I/O error - " + ioe);
            }
        }
    }
}
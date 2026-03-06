import java.io.*;
import javax.swing.*;

public class JavaOutputStream {

    public static void main(String args[]) {

        JFileChooser chooser = new JFileChooser();

        // Pilih file sumber
        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) return;
        File source = chooser.getSelectedFile();

        // Pilih file tujuan
        result = chooser.showSaveDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) return;
        File destination = chooser.getSelectedFile();

        try {
            InputStream input = new FileInputStream(source);
            OutputStream output = new FileOutputStream(destination);

            int data = input.read();

            while (data != -1) {
                output.write(data);
                data = input.read();
            }

            input.close();
            output.close();

            JOptionPane.showMessageDialog(null,
                    "File berhasil dicopy!\n\n" +
                    "File Input  : " + source.getName() +
                    "\nFile Output : " + destination.getName());
        }
        catch (IOException ioe) {
            System.err.println("I/O error - " + ioe);
        }
    }
}
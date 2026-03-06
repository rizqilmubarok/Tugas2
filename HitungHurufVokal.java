import java.io.*;
import javax.swing.*;

public class HitungHurufVokal {

    public static void main(String[] args) {

        int a = 0, i = 0, u = 0, e = 0, o = 0;

        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            try {
                BufferedReader br = new BufferedReader(new FileReader(file));
                int data;

                while ((data = br.read()) != -1) {
                    char ch = Character.toLowerCase((char) data);

                    switch (ch) {
                        case 'a': a++; break;
                        case 'i': i++; break;
                        case 'u': u++; break;
                        case 'e': e++; break;
                        case 'o': o++; break;
                    }
                }

                br.close();

                JOptionPane.showMessageDialog(null,
                        "Jumlah huruf vokal dalam file:\n\n" +
                        "a = " + a + "\n" +
                        "i = " + i + "\n" +
                        "u = " + u + "\n" +
                        "e = " + e + "\n" +
                        "o = " + o);
            }
            catch (IOException ex) {
                System.out.println("Terjadi kesalahan: " + ex);
            }
        }
    }
}
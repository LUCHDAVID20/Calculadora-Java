
package calculadora;

import javax.swing.*;
import java.io.*;
/**
 *
 * @author DavidLuch
 */
public class Historial extends JFrame {

    public Historial() {
        setTitle("Historial de Operaciones");
        setSize(300, 400);
        JTextArea area = new JTextArea();
        area.setEditable(false);
        try (BufferedReader br = new BufferedReader(new FileReader("bitacoraCalculadora.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                area.append(linea + "\n");
            }
        } catch (IOException ex) {
            area.setText("No hay historial disponible.");
        }
        add(new JScrollPane(area));
    }
}

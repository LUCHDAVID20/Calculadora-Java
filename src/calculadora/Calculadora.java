
package calculadora;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
/**
 *
 * @author DavidLuch
 */
public class Calculadora extends JFrame implements ActionListener, KeyListener {

    JTextField pantalla;
    double num1, num2, resultado;
    char operador;
    boolean nuevoNumero = true;

    public Calculadora() {
        // Ventana principal
        setTitle("Calculadora");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

     
        pantalla = new JTextField("0");
        pantalla.setEditable(false);
        pantalla.setFont(new Font("Arial", Font.BOLD, 28));
        pantalla.setHorizontalAlignment(SwingConstants.RIGHT);
        add(pantalla, BorderLayout.NORTH);

    
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(4, 4, 5, 5));
        String[] botones = {
                "1","2","3","/",
                "4","5","6","*",
                "7","8","9","-",
                "0",".","=","+"
        };

        for (String texto : botones) {
            JButton boton = new JButton(texto);
            boton.setFont(new Font("Arial", Font.BOLD, 20));
            boton.addActionListener(this);
            panelBotones.add(boton);
        }
        add(panelBotones, BorderLayout.CENTER);

       
        JMenuBar menuBar = new JMenuBar();
        JMenu menuOpciones = new JMenu("Opciones");
        JMenuItem itemNuevo = new JMenuItem("Nuevo");
        JMenuItem itemHistorial = new JMenuItem("Historial");
        itemNuevo.addActionListener(e -> nuevo());
        itemHistorial.addActionListener(e -> mostrarHistorial());
        menuOpciones.add(itemNuevo);
        menuOpciones.add(itemHistorial);

        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemManual = new JMenuItem("Manual de Usuario");
        itemManual.addActionListener(e -> mostrarManual());
        menuAyuda.add(itemManual);

        menuBar.add(menuOpciones);
        menuBar.add(menuAyuda);
        setJMenuBar(menuBar);

        addKeyListener(this);
        setFocusable(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();
        Toolkit.getDefaultToolkit().beep(); // Sonido

        if (comando.matches("[0-9\\.]")) {
            if (nuevoNumero) {
                pantalla.setText("");
                nuevoNumero = false;
            }
            pantalla.setText(pantalla.getText() + comando);
        } else if (comando.matches("[+\\-*/]")) {
            num1 = Double.parseDouble(pantalla.getText());
            operador = comando.charAt(0);
            nuevoNumero = true;
        } else if (comando.equals("=")) {
            num2 = Double.parseDouble(pantalla.getText());
            switch (operador) {
                case '+': resultado = num1 + num2; break;
                case '-': resultado = num1 - num2; break;
                case '*': resultado = num1 * num2; break;
                case '/': resultado = num2 != 0 ? num1 / num2 : 0; break;
            }
            pantalla.setText(String.valueOf(resultado));
            guardarEnBitacora(num1 + " " + operador + " " + num2 + " = " + resultado);
            nuevoNumero = true;
        }
    }

 
    private void nuevo() {
        pantalla.setText("0");
        guardarEnBitacora("Nuevo");
        num1 = num2 = resultado = 0;
        operador = ' ';
        nuevoNumero = true;
    }

    // Guarda en archivo bitácora
    private void guardarEnBitacora(String texto) {
        try (FileWriter fw = new FileWriter("bitacoraCalculadora.txt", true)) {
            fw.write(texto + "\n");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar en bitácora");
        }
    }

  
    private void mostrarHistorial() {
        Historial hist = new Historial();
        hist.setVisible(true);
    }

    
    private void mostrarManual() {
        JOptionPane.showMessageDialog(this,
                "Manual de Usuario:\n" +
                        "1. Use el teclado o los botones para ingresar números.\n" +
                        "2. Haga clic en los operadores para realizar operaciones.\n" +
                        "3. Presione 'Nuevo' para reiniciar.\n" +
                        "4. Revise el historial en 'Opciones > Historial'.",
                "Ayuda", JOptionPane.INFORMATION_MESSAGE);
    }

    // Eventos de teclado
    @Override
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        if ((c >= '0' && c <= '9') || c == '.') {
            Toolkit.getDefaultToolkit().beep();
            if (nuevoNumero) {
                pantalla.setText("");
                nuevoNumero = false;
            }
            pantalla.setText(pantalla.getText() + c);
        } else if (c == '+' || c == '-' || c == '*' || c == '/') {
            num1 = Double.parseDouble(pantalla.getText());
            operador = c;
            nuevoNumero = true;
        } else if (c == '\n') { // Enter
            num2 = Double.parseDouble(pantalla.getText());
            switch (operador) {
                case '+': resultado = num1 + num2; break;
                case '-': resultado = num1 - num2; break;
                case '*': resultado = num1 * num2; break;
                case '/': resultado = num2 != 0 ? num1 / num2 : 0; break;
            }
            pantalla.setText(String.valueOf(resultado));
            guardarEnBitacora(num1 + " " + operador + " " + num2 + " = " + resultado);
            nuevoNumero = true;
        }
    }
    @Override public void keyPressed(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculadora().setVisible(true));
    }
}

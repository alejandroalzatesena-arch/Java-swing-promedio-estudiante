import javax.swing.*;
import java.awt.*;

public class VentanaNotas extends JFrame {
    private JTextField txtNombre, txtMateria, txtN1, txtN2, txtN3;
    private JLabel lblResultado;

    public VentanaNotas() {
        setTitle("Sistema de Calificaciones");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        componentesInterfaz();
    }

    private void componentesInterfaz() {
        crearLabel("Nombre Estudiante:", 20);
        txtNombre = new JTextField();
        txtNombre.setBounds(50, 45, 280, 30);

        crearLabel("Materia:", 85);
        txtMateria = new JTextField();
        txtMateria.setBounds(50, 110, 280, 30);

        crearLabel("Nota 1:", 155);
        txtN1 = new JTextField(); 
        txtN1.setBounds(50, 180, 60, 30);

        crearLabel("Nota 2:", 155, 150);
        txtN2 = new JTextField(); 
        txtN2.setBounds(150, 180, 60, 30);

        crearLabel("Nota 3:", 155, 250);
        txtN3 = new JTextField(); 
        txtN3.setBounds(250, 180, 60, 30);

        JButton btnCalcular = new JButton("CALCULAR Y GUARDAR");
        btnCalcular.setBounds(50, 230, 280, 40);

        lblResultado = new JLabel("<html><center>Ingrese datos</center></html>", SwingConstants.CENTER);
        lblResultado.setBounds(50, 290, 280, 120);
        lblResultado.setOpaque(true);
        lblResultado.setBackground(Color.WHITE);
        lblResultado.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        btnCalcular.addActionListener(e -> {
            try {
                String nom = txtNombre.getText();
                String mat = txtMateria.getText();
                double n1 = Double.parseDouble(txtN1.getText());
                double n2 = Double.parseDouble(txtN2.getText());
                double n3 = Double.parseDouble(txtN3.getText());

                Estudiante alumno = new Estudiante(nom, mat, n1, n2, n3);
                double prom = alumno.calcularPromedio();
                String estado = alumno.obtenerEstado();

                lblResultado.setText("<html><center>ESTUDIANTE: " + alumno.getNombre().toUpperCase() + 
                                     "<br>MATERIA: " + alumno.getMateria().toUpperCase() +
                                     "<br>PROMEDIO: " + String.format("%.2f", prom) + 
                                     "<br>ESTADO: " + estado + "</center></html>");

                actualizarColor(estado);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en los datos.");
            }
        });

        add(txtNombre); add(txtMateria); add(txtN1); add(txtN2); add(txtN3);
        add(btnCalcular); add(lblResultado);
    }

    private void crearLabel(String t, int y) {
        JLabel l = new JLabel(t); 
        l.setBounds(50, y, 150, 25); 
        add(l);
    }

    private void crearLabel(String t, int y, int x) {
        JLabel l = new JLabel(t); 
        l.setBounds(x, y, 150, 25); 
        add(l);
    }

    private void actualizarColor(String estado) {
        if (estado.equals("APROBADO")) {
            lblResultado.setBackground(Color.GREEN);
            lblResultado.setForeground(Color.BLACK);
        } else if (estado.equals("PUEDE RECUPERAR")) {
            lblResultado.setBackground(Color.YELLOW);
            lblResultado.setForeground(Color.BLACK);
        } else {
            lblResultado.setBackground(Color.RED);
            lblResultado.setForeground(Color.WHITE);
        }
    }
}
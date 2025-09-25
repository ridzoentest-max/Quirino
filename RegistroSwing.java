import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

class Persona {
    private String nombre;
    private boolean activa;

    public Persona(String nombre) {
        this.nombre = nombre;
        this.activa = true;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isActiva() {
        return activa;
    }

    public void darDeBaja() {
        activa = false;
    }

    @Override
    public String toString() {
        return nombre + (activa ? " [ACTIVA]" : " [BAJA]");
    }
}

public class RegistroSwing extends JFrame {
    private ArrayList<Persona> personas;

    public RegistroSwing() {
        personas = new ArrayList<>();
        setTitle("Registro de Personas");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 2, 10, 10));

        JButton btnAlta = new JButton("Dar de Alta");
        JButton btnBaja = new JButton("Dar de Baja");
        JButton btnStatus = new JButton("Status");
        JButton btnSalir = new JButton("Salir");

        panel.add(btnAlta);
        panel.add(btnBaja);
        panel.add(btnStatus);
        panel.add(btnSalir);

        add(panel);

        
        btnAlta.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(this, "Nombre de la persona:");
            if (nombre != null && !nombre.isBlank()) {
                personas.add(new Persona(nombre));
                JOptionPane.showMessageDialog(this, "Registrado con éxito.");
            }
        });

       
        btnBaja.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(this, "Nombre a dar de baja:");
            if (nombre != null && !nombre.isBlank()) {
                for (Persona p : personas) {
                    if (p.getNombre().equalsIgnoreCase(nombre) && p.isActiva()) {
                        p.darDeBaja();
                        JOptionPane.showMessageDialog(this, "Persona dada de baja.");
                        return;
                    }
                }
                JOptionPane.showMessageDialog(this, "No se encontró persona activa con ese nombre.");
            }
        });

    
        btnStatus.addActionListener(e -> {
            String menu = """
                    --- STATUS ---
                    1. Mostrar Activos
                    2. Mostrar Bajas
                    3. Cancelar
                    """;

            String opcionStr = JOptionPane.showInputDialog(this, menu, "Submenú Status", JOptionPane.QUESTION_MESSAGE);

            if (opcionStr != null) {
                try {
                    int opcion = Integer.parseInt(opcionStr);
                    switch (opcion) {
                        case 1 -> mostrarActivos();
                        case 2 -> mostrarBajas();
                        case 3 -> JOptionPane.showMessageDialog(this, "Regresando al menú principal...");
                        default -> JOptionPane.showMessageDialog(this, "Opción inválida.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Debes ingresar un número.");
                }
            }
        });

      
        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void mostrarActivos() {
        StringBuilder sb = new StringBuilder("Personas ACTIVAS:\n");
        for (Persona p : personas) {
            if (p.isActiva()) sb.append(p).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void mostrarBajas() {
        StringBuilder sb = new StringBuilder("Personas DADAS DE BAJA:\n");
        for (Persona p : personas) {
            if (!p.isActiva()) sb.append(p).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegistroSwing().setVisible(true));
    }
}

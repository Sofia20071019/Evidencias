import javax.swing.*;
import java.util.ArrayList;

class Persona {
    String nombre;
    String fechaNacimiento;

    public Persona(String nombre, String fechaNacimiento) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombre() {
        return nombre;
    }
}

class Empleado extends Persona {
    String fechaContratacion;
    double salario;

    public Empleado(String nombre, String fechaNacimiento, String fechaContratacion, double salario) {
        super(nombre, fechaNacimiento);
        this.fechaContratacion = fechaContratacion;
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public String getFechaContratacion() {
        return fechaContratacion;
    }

    public double calcularSalario() {
        return salario;
    }
}

class Secretario extends Empleado {
    int hijos;

    public Secretario(String nombre, String fechaNacimiento, String fechaContratacion, double salario, int hijos) {
        super(nombre, fechaNacimiento, fechaContratacion, salario);
        this.hijos = hijos;
    }

    public double calcularSalario() {
        return salario + (hijos * 150000);
    }
}

class Vendedor extends Empleado {
    double ventasMensuales;

    public Vendedor(String nombre, String fechaNacimiento, String fechaContratacion, double salario,
            double ventasMensuales) {
        super(nombre, fechaNacimiento, fechaContratacion, salario);
        this.ventasMensuales = ventasMensuales;
    }

    public double calcularSalario() {
        if (ventasMensuales > 1000000) {
            return salario + (ventasMensuales * 0.03);
        } else {
            return salario + (ventasMensuales * 0.02);
        }
    }
}

public class empresa {
    public static void main(String[] args) {
        ArrayList<Empleado> empleados = new ArrayList<>();
        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "Menu\n" +
                            "1. Agregar Secretario\n" +
                            "2. Agregar Vendedor\n" +
                            "3. Mostrar Empleados\n" +
                            "4. Salir"));

            if (opcion == 1) {
                String nombre = JOptionPane.showInputDialog("Digite su nombre: ");
                String fechaNacimiento = JOptionPane.showInputDialog("Digite su fecha de nacimiento: ");
                String fechaContratacion = JOptionPane.showInputDialog("Digite su fecha de contratacion: ");
                double salario = Double.parseDouble(JOptionPane.showInputDialog("Digite su salario basico: "));
                int hijos = Integer.parseInt(JOptionPane.showInputDialog("Digite el numero de hijos: "));

                empleados.add(new Secretario(nombre, fechaNacimiento, fechaContratacion, salario, hijos));

            } else if (opcion == 2) {
                String nombre = JOptionPane.showInputDialog("Digite su nombre: ");
                String fechaNacimiento = JOptionPane.showInputDialog("Digite su fecha de nacimiento: ");
                String fechaContratacion = JOptionPane.showInputDialog("Digite su fecha de contratacion: ");
                double salario = Double.parseDouble(JOptionPane.showInputDialog("Digite su salario basico: "));
                double ventasMensuales = Double
                        .parseDouble(JOptionPane.showInputDialog("Digite sus ventas mensuales: "));

                empleados.add(new Vendedor(nombre, fechaNacimiento, fechaContratacion, salario, ventasMensuales));

            } else if (opcion == 3) {
                String lista = "Empleados registrados: \n";
                for (Empleado emp : empleados) {
                    lista += "- " + emp.getNombre() +
                            " | Salario calculado: " + emp.calcularSalario() + "\n";
                }
                JOptionPane.showMessageDialog(null, lista);
            }

        } while (opcion != 4);

        JOptionPane.showMessageDialog(null, "Gracias por usar el programa");
    }
}

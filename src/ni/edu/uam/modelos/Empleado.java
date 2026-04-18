package ni.edu.uam.modelos;

public class Empleado extends Persona {
    private double salario;

    public Empleado(String cedula, String nombre, String apellido, String email, String telefono, String direccion, double salario) {
        super(cedula, nombre, apellido, email, telefono, direccion);
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Empleado\n " +
                "Nombre: " + this.getNombre() + " " + this.getApellido() +
                "\nSalario: " + salario +
                "\n";
    }
}

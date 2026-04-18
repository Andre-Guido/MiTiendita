import ni.edu.uam.modelos.Empleado;
import ni.edu.uam.modelos.Persona;

public class Main {
    public static void main(String[] args) {
        Persona rommel = new Empleado("001", "Rommel", "Muñóz", "rommelmg@uamv.edu.ni", "83957280", "Managua", 5000.0);
        System.out.println(rommel);
    }
}

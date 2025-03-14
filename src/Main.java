import model.Empleado;
import model.EmpleadoMedioTiempo;
import model.EmpleadoTiempoCompleto;
import service.EmpleadoService;

public class Main {
    public static void main(String[] args) {
        EmpleadoService servicio = new EmpleadoService();
        Empleado empleado1 = new EmpleadoTiempoCompleto("Maicol", 12.345);
        Empleado empleado2 = new EmpleadoMedioTiempo("Andres", 5, 5.23);

        servicio.agregarEmpleado(empleado1);
        servicio.agregarEmpleado(empleado2);

        servicio.listarEmpleados();


    }
}
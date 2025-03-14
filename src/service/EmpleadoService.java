package service;

import model.Empleado;

import java.util.ArrayList;
import java.util.List;

public class EmpleadoService {
    private List<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado empleado){
        empleados.add(empleado);
    }

    public void listarEmpleados(){
        for (Empleado e : empleados){
            System.out.println("Empleado: " + e.getNombre() +  " - Salario: " + e.calcularSalario());
        }
    }

}

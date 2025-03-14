package model;

public class EmpleadoMedioTiempo extends Empleado{
private Integer horasTrabajadas;
private double valorHora;

    public EmpleadoMedioTiempo(String nombre, Integer horasTrabajadas, double valorHora) {
        super(nombre, 0);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * valorHora;
    }
}

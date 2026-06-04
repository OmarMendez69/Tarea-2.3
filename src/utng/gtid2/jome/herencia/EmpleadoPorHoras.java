package utng.gtid2.jome.herencia;

// Empleados externos que cobran por hora trabajada
public class EmpleadoPorHoras extends Empleado {
    private int horasTrabajadas;
    private double tarifaHora;

    public EmpleadoPorHoras(String nombre, String departamento, int horasTrabajadas, double tarifaHora) {
        super(nombre, departamento);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
    }

    // Sirve para leer las horas desde el Main
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    // Multiplica las horas por lo que vale cada una
    @Override
    public double calcularSalario() {
        return horasTrabajadas * tarifaHora;
    }

    @Override
    public String toString() {
        return super.toString() + " (Por Horas)";
    }
}
package utng.gtid2.jome.herencia;

// Empleados que cobran un sueldo fijo al mes mas un bono
public class EmpleadoFijo extends Empleado {
    private double salarioMensual;
    private double bono;

    public EmpleadoFijo(String nombre, String departamento, double salarioMensual, double bono) {
        super(nombre, departamento); // Llama al constructor del padre
        this.salarioMensual = salarioMensual;
        this.bono = bono;
    }

    // Suma el sueldo y el bono fijo
    @Override
    public double calcularSalario() {
        return salarioMensual + bono;
    }

    @Override
    public String toString() {
        return super.toString() + " (Fijo)";
    }
}
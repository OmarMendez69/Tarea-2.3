package utng.gtid2.jome.herencia;

// Clase base para todos los empleados de la UTNG
public class Empleado {
    protected String nombre;
    protected String departamento;
    protected int numEmpleado;
    private static int contadorEmpleados = 0; // Para dar el ID de forma automatica

    // Constructor que autoincrementa el numero de empleado
    public Empleado(String nombre, String departamento) {
        contadorEmpleados++;
        this.numEmpleado = contadorEmpleados;
        this.nombre = nombre;
        this.departamento = departamento;
    }

    // Regresa el sueldo base pq los hijos lo van a cambiar
    public double calcularSalario() {
        return 0.0;
    }

    // Imprime los datos basicos en consola
    public void mostrarInfo() {
        System.out.println("Empleado #" + numEmpleado + ": " + nombre + " | Depto: " + departamento);
    }

    // Formato de texto para el reporte final
    @Override
    public String toString() {
        return "[" + numEmpleado + "] " + nombre + " | " + departamento + " | $" + calcularSalario();
    }
}
package utng.gtid2.jome.herencia;

// Clase para los profes de la uni
public class Docente extends Empleado {
    private int materiasImpartidas;
    private double pagoMateria;

    public Docente(String nombre, String departamento, int materiasImpartidas, double pagoMateria) {
        super(nombre, departamento);
        this.materiasImpartidas = materiasImpartidas;
        this.pagoMateria = pagoMateria;
    }

    // Si da 3 o mas materias, se le dan 1500 extras omg
    public double bonoCatedra() {
        return (materiasImpartidas >= 3) ? 1500.0 : 0.0;
    }

    // Metodo unico de esta clase para asignar materia
    public void asignarMateria(String materia) {
        System.out.println("Materia '" + materia + "' asignada con exito al docente " + nombre);
    }

    // Calcula el sueldo por materias mas su bono si aplica
    @Override
    public double calcularSalario() {
        return (materiasImpartidas * pagoMateria) + bonoCatedra();
    }

    @Override
    public String toString() {
        return super.toString() + " (Docente)";
    }
}
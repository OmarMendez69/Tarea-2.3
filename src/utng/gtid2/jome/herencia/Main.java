package utng.gtid2.jome.herencia;

// Clase principal para correr todo el sistema
public class Main {
    public static void main(String[] args) {
        // Arreglo mixto con 6 empleados
        Empleado[] empleados = new Empleado[6];
        
        empleados[0] = new EmpleadoFijo("Apolinar Trejo", "TI", 15000.0, 2000.0);
        empleados[1] = new EmpleadoFijo("Omar Mendez", "Contabilidad", 12000.0, 1500.0);
        empleados[2] = new EmpleadoPorHoras("Fulanito Detal", "Soporte", 40, 150.0);
        empleados[3] = new EmpleadoPorHoras("P,Diddy", "Redes", 35, 120.0);
        empleados[4] = new Docente("Juanito Perez", "TI", 4, 2500.0);
        empleados[5] = new Docente("Albert Einstein", "TI", 2, 3000.0);

        System.out.println("REPORTE DE EMPLEADOS");
        generarReporte(empleados);
    }

    // Recorre la lista y suma todos los sueldos del mes
    public static double calcularNomina(Empleado[] empleados) {
        double total = 0.0;
        for (Empleado e : empleados) {
            if (e != null) {
                total += e.calcularSalario();
            }
        }
        return total;
    }

    // Imprime la info completa y usa instanceof para acciones unicas
    public static void generarReporte(Empleado[] empleados) {
        for (Empleado e : empleados) {
            if (e != null) {
                System.out.println(e); // Llama al toString del objeto real
                
                // Si es un profe, le asigna POO de una vez
                if (e instanceof Docente d) {
                    d.asignarMateria("POO");
                } 
                // Si es por horas, muestra cuantas horas metio al mes
                else if (e instanceof EmpleadoPorHoras h) {
                    System.out.println("-> Horas registradas: " + h.getHorasTrabajadas());
                }
                System.out.println("........");
            }
        }
        // Muestra el total de dinero acumulado de toda la nomina
        System.out.printf("TOTAL DE LA NOMINA ACUMULADA: $%.2f%n", calcularNomina(empleados));
    }
}
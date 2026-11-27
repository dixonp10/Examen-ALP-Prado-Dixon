import java.util.ArrayList;

public class GestionAcademica {
    private ArrayList<Estudiante> estudiantes;

    public GestionAcademica() {
        this.estudiantes = new ArrayList<>();
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public boolean existeCodigo(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    public boolean registrarEstudiante(Estudiante nuevo) {
        if (existeCodigo(nuevo.getCodigo())) {
            return false;
        }
        estudiantes.add(nuevo);
        return true;
    }

    public Estudiante buscarPorCodigo(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo)) {
                return e;
            }
        }
        return null;
    }

    public void listarEstudiantes() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados en el sistema.");
            return;
        }
        System.out.println("\n--- LISTADO DE ESTUDIANTES ---");
        for (Estudiante e : estudiantes) {
            System.out.println(e.toString());
        }
    }

    public void generarReporteAcademico() {
        if (estudiantes.isEmpty()) {
            System.out.println("No es posible generar el reporte: la lista de estudiantes esta vacia.");
            return;
        }

        int total = estudiantes.size();
        int aprobados = 0;
        int reprobados = 0;
        double sumaPromedios = 0.0;

        Estudiante mejorEstudiante = estudiantes.get(0);
        Estudiante peorEstudiante = estudiantes.get(0);

        for (Estudiante e : estudiantes) {
            double prom = e.calcularPromedio();
            sumaPromedios += prom;

            if (e.obtenerEstado().equals("APROBADO")) {
                aprobados++;
            } else {
                reprobados++;
            }

            if (prom > mejorEstudiante.calcularPromedio()) {
                mejorEstudiante = e;
            }
            if (prom < peorEstudiante.calcularPromedio()) {
                peorEstudiante = e;
            }
        }

        double promedioGeneral = sumaPromedios / total;
        double porcentajeAprobados = ((double) aprobados / total) * 100.0;

        System.out.println("\n==========================================");
        System.out.println("       REPORTE ACADEMICO DEL CURSO        ");
        System.out.println("==========================================");
        System.out.println("Total de estudiantes   : " + total);
        System.out.println("Cantidad de aprobados  : " + aprobados);
        System.out.println("Cantidad de reprobados : " + reprobados);
        System.out.printf("Promedio general curso : %.2f%n", promedioGeneral);
        System.out.printf("Porcentaje aprobados   : %.2f%%%n", porcentajeAprobados);
        System.out.printf("Mayor promedio         : %s (%s) - %.2f%n",
                mejorEstudiante.getNombre(), mejorEstudiante.getCodigo(), mejorEstudiante.calcularPromedio());
        System.out.printf("Menor promedio         : %s (%s) - %.2f%n",
                peorEstudiante.getNombre(), peorEstudiante.getCodigo(), peorEstudiante.calcularPromedio());

        System.out.println("\n--- Estudiantes con promedio inferior al general ---");
        boolean hayInferiores = false;
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < promedioGeneral) {
                System.out.printf("- %s (%s): %.2f%n", e.getNombre(), e.getCodigo(), e.calcularPromedio());
                hayInferiores = true;
            }
        }
        if (!hayInferiores) {
            System.out.println("Ningun estudiante tiene promedio inferior al general.");
        }

        // Copia para ordenar de mayor a menor sin alterar el orden original de registro
        ArrayList<Estudiante> ordenados = new ArrayList<>(estudiantes);
        for (int i = 0; i < ordenados.size() - 1; i++) {
            for (int j = 0; j < ordenados.size() - 1 - i; j++) {
                if (ordenados.get(j).calcularPromedio() < ordenados.get(j + 1).calcularPromedio()) {
                    Estudiante temp = ordenados.get(j);
                    ordenados.set(j, ordenados.get(j + 1));
                    ordenados.set(j + 1, temp);
                }
            }
        }

        System.out.println("\n--- Listado ordenado de mayor a menor promedio ---");
        for (int i = 0; i < ordenados.size(); i++) {
            Estudiante e = ordenados.get(i);
            System.out.printf("%d. %s (%s) - Promedio: %.2f [%s]%n",
                    (i + 1), e.getNombre(), e.getCodigo(), e.calcularPromedio(), e.obtenerEstado());
        }
        System.out.println("==========================================");
    }
}

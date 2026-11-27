import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionAcademica gestion = new GestionAcademica();

        // Recuperacion automatica al iniciar
        gestion.setEstudiantes(GestorArchivos.cargarRegistros());

        int opcion = 0;
        do {
            System.out.println("\n===================");
            System.out.println("SISTEMA AULALOGIC");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Listar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Generar reporte academico");
            System.out.println("5. Guardar registros");
            System.out.println("6. Salir");
            System.out.println("===================");
            System.out.print("Seleccione una opcion: ");

            String entrada = sc.nextLine().trim();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    registrarNuevoEstudiante(sc, gestion);
                    break;
                case 2:
                    gestion.listarEstudiantes();
                    break;
                case 3:
                    buscarEstudiantePorCodigo(sc, gestion);
                    break;
                case 4:
                    gestion.generarReporteAcademico();
                    break;
                case 5:
                    GestorArchivos.guardarRegistros(gestion.getEstudiantes());
                    break;
                case 6:
                    GestorArchivos.guardarRegistros(gestion.getEstudiantes());
                    System.out.println("Saliendo del sistema AulaLogic. Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion invalida. Por favor ingrese un numero entre 1 y 6.");
            }
        } while (opcion != 6);

        sc.close();
    }

    private static void registrarNuevoEstudiante(Scanner sc, GestionAcademica gestion) {
        String codigo;
        while (true) {
            System.out.print("Ingrese el codigo del estudiante: ");
            codigo = sc.nextLine().trim();
            if (codigo.isEmpty() || codigo.contains(";")) {
                System.out.println("Error: El codigo no puede estar vacio ni contener punto y coma (;).");
            } else if (gestion.existeCodigo(codigo)) {
                System.out.println("Error: El codigo '" + codigo + "' ya se encuentra registrado.");
            } else {
                break;
            }
        }

        String nombre;
        while (true) {
            System.out.print("Ingrese el nombre completo: ");
            nombre = sc.nextLine().trim();
            if (nombre.isEmpty() || nombre.contains(";")) {
                System.out.println("Error: El nombre no puede estar vacio ni contener punto y coma (;).");
            } else {
                break;
            }
        }

        int[] notas = new int[3];
        for (int i = 0; i < 3; i++) {
            notas[i] = leerNotaValida(sc, "Ingrese la calificacion " + (i + 1) + " (0 - 20): ");
        }

        Estudiante est = new Estudiante(codigo, nombre, notas);
        gestion.registrarEstudiante(est);
        System.out.println("Estudiante registrado exitosamente: " + est.getNombre());
    }

    private static int leerNotaValida(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                int nota = Integer.parseInt(entrada);
                if (nota >= 0 && nota <= 20) {
                    return nota;
                } else {
                    System.out.println("Error: La calificacion debe estar entre 0 y 20.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
            }
        }
    }

    private static void buscarEstudiantePorCodigo(Scanner sc, GestionAcademica gestion) {
        System.out.print("Ingrese el codigo del estudiante a buscar: ");
        String codigo = sc.nextLine().trim();
        Estudiante encontrado = gestion.buscarPorCodigo(codigo);

        if (encontrado != null) {
            System.out.println("\n--- DATOS DEL ESTUDIANTE ---");
            System.out.println("Codigo    : " + encontrado.getCodigo());
            System.out.println("Nombre    : " + encontrado.getNombre());
            int[] n = encontrado.getNotas();
            System.out.println("Notas     : " + n[0] + ", " + n[1] + ", " + n[2]);
            System.out.printf("Promedio  : %.2f%n", encontrado.calcularPromedio());
            System.out.println("Nota Max  : " + encontrado.obtenerNotaMaxima());
            System.out.println("Nota Min  : " + encontrado.obtenerNotaMinima());
            System.out.println("Estado    : " + encontrado.obtenerEstado());
        } else {
            System.out.println("No se encontro ningun estudiante con el codigo: " + codigo);
        }
    }
}

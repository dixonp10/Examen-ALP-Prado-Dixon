public class Estudiante {
    // CAMBIAR ESTE VALOR SEGUN LA VARIANTE ASIGNADA (A=11, B=12, C=13, D=14, E=15, F=16, G=17, H=18)
    public static final double LIMITE_APROBACION = 14.0;

    private String codigo;
    private String nombre;
    private int[] notas;

    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notas = notas;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int[] getNotas() {
        return notas;
    }

    public void setNotas(int[] notas) {
        this.notas = notas;
    }

    public double calcularPromedio() {
        int suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        return (double) suma / notas.length;
    }

    public int obtenerNotaMaxima() {
        int max = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > max) {
                max = notas[i];
            }
        }
        return max;
    }

    public int obtenerNotaMinima() {
        int min = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] < min) {
                min = notas[i];
            }
        }
        return min;
    }

    public String obtenerEstado() {
        if (calcularPromedio() >= LIMITE_APROBACION) {
            return "APROBADO";
        } else {
            return "REPROBADO";
        }
    }

    @Override
    public String toString() {
        return String.format("Codigo: %s | Nombre: %s | Notas: [%d, %d, %d] | Promedio: %.2f | Max: %d | Min: %d | Estado: %s",
                codigo, nombre, notas[0], notas[1], notas[2],
                calcularPromedio(), obtenerNotaMaxima(), obtenerNotaMinima(), obtenerEstado());
    }
}

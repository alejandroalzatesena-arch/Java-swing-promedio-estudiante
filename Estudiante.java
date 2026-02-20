public class Estudiante {
    private String nombre;
    private String materia;
    private double n1, n2, n3;

    public Estudiante(String nombre, String materia, double n1, double n2, double n3) {
        this.nombre = nombre;
        this.materia = materia;
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
    }

    public double calcularPromedio() {
        return (n1 + n2 + n3) / 3;
    }

    public String obtenerEstado() {
        double promedio = calcularPromedio();
        if (promedio >= 3.0) return "APROBADO";
        if (promedio >= 2.5) return "PUEDE RECUPERAR";
        return "REPROBADO - NO RECUPERA";
    }

    public String getNombre() { return nombre; }
    public String getMateria() { return materia; }
}


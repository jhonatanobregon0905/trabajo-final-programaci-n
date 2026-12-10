package model;

public class ClienteRepositorio {
    private static final int MAX = 100;

    private final String[] nombres = new String[MAX];
    private final String[] fechas = new String[MAX];
    private final String[] profesiones = new String[MAX];
    private final double[] promedios = new double[MAX];
    private int total = 0;

    public boolean guardar(String nombre, String fecha, String profesion, double promedio) {
        if (total >= MAX) return false;
        nombres[total] = nombre;
        fechas[total] = fecha;
        profesiones[total] = profesion;
        promedios[total] = promedio;
        total++;
        return true;
    }

    public int getTotal() { return total; }
    public String getNombre(int i) { return nombres[i]; }
    public String getFecha(int i) { return fechas[i]; }
    public String getProfesion(int i) { return profesiones[i]; }
    public double getPromedio(int i) { return promedios[i]; }
}

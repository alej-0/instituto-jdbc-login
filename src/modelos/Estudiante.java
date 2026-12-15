package modelos;

public class Estudiante {
    private int id ;
    private String nombre, apellido;
    private String carrera;
    private int edad;
    private double promedio;

    public Estudiante(String nombre, String apeliido, String carrera, int edad, double promedio) {
        this.nombre = nombre;
        this.apellido = apeliido;
        this.carrera = carrera;
        this.edad = edad;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCarrera() {
        return carrera;
    }

    public int getEdad() {
        return edad;
    }

    public double getPromedio() {
        return promedio;
    }
}

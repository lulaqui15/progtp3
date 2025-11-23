public class Estudiante extends Persona implements MiembroUniversidad {
    private String carrera;
    private ListaEnlazada materias;  

    public Estudiante(String nombre, String apellido, int edad, String documento, String carrera) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.materias = new ListaEnlazada();
    }

    public void agregarMateria(Materia materia) {
        materias.agregar(materia);
    }

    
    public double calcularPromedio() {
        return calcularPromedioRecursivo(materias.getCabeza(), 0, 0.0);
    }

    public static double calcularPromedioRecursivo(Nodo actual, int contador, double suma) {
        if (actual == null) {
            return contador == 0 ? 0 : suma / contador;
        }
        Materia materia = (Materia) actual.dato;
        return calcularPromedioRecursivo(actual.siguiente, contador + 1, suma + materia.getCalificacion());
    }

    public String obtenerRol() {
        return "Estudiante";
    }

    public String obtenerInformacion() {
        return "Estudiante: " + nombre + " " + apellido + " - Carrera: " + carrera + " - Materias: " + materias.tamaño();
    }
}
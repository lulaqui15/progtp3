public class Profesor extends Persona implements MiembroUniversidad {
    private String especialidad;
    private ListaEnlazada materiasAsignadas;  

    public Profesor(String nombre, String apellido, int edad, String documento, String especialidad) {
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.materiasAsignadas = new ListaEnlazada();
    }

    public void asignarMateria(Materia materia) {
        materiasAsignadas.agregar(materia);
    }

    public String obtenerRol() {
        return "Profesor";
    }

    public String obtenerInformacion() {
        return "Profesor: " + nombre + " " + apellido + " - Especialidad: " + especialidad + " - Materias Asignadas: " + materiasAsignadas.tamaño();
    }
}
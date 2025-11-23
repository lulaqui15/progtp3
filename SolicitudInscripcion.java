public class SolicitudInscripcion {
    private Estudiante estudiante;
    private Materia materia;
    private String fechaSolicitud;
    private String estado;

    public SolicitudInscripcion(Estudiante estudiante, Materia materia, String fechaSolicitud) {
        this.estudiante = estudiante;
        this.materia = materia;
        this.fechaSolicitud = fechaSolicitud;
        this.estado = "pendiente";
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Materia getMateria() {
        return materia;
    }
}
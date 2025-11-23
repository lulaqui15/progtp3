public class CambioNota {
    private String estudianteId;
    private String materiaId;
    private double notaAnterior;
    private double notaNueva;
    private String fecha;

    public CambioNota(String estudianteId, String materiaId, double notaAnterior, double notaNueva, String fecha) {
        this.estudianteId = estudianteId;
        this.materiaId = materiaId;
        this.notaAnterior = notaAnterior;
        this.notaNueva = notaNueva;
        this.fecha = fecha;
    }

    public String getEstudianteId() {
        return estudianteId;
    }

    public String getMateriaId() {
        return materiaId;
    }

    public double getNotaAnterior() {
        return notaAnterior;
    }

    public double getNotaNueva() {
        return notaNueva;
    }

    public String getFecha() {
        return fecha;
    }

    public String toString() {
        return "Cambio de Nota [Estudiante: " + estudianteId + 
               ", Materia: " + materiaId + 
               ", Nota Anterior: " + notaAnterior + 
               ", Nota Nueva: " + notaNueva + 
               ", Fecha: " + fecha + "]";
    }
}
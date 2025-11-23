public class Materia {
    private String nombre;
    private String codigo;
    private double calificacion;
    private Profesor profesor;

    public Materia(String nombre, String codigo, Profesor profesor, double calificacion) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.profesor = profesor;
        this.calificacion = calificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public void cambiarCalificacionSimple(double nuevaCalificacion) {
        this.calificacion = nuevaCalificacion;
    }

    
    public CambioNota cambiarCalificacion(double nuevaCalificacion, String estudianteId, HistorialCambios historial) {
        double notaAnterior = this.calificacion;
        this.calificacion = nuevaCalificacion;
        
      
        String fecha = "2025-01-20";
        
      
        CambioNota cambio = new CambioNota(estudianteId, this.codigo, notaAnterior, nuevaCalificacion, fecha);
        
      
        historial.registrarCambio(cambio);
        
        return cambio;
    }

    public static double calcularPromedioRecursivo(Nodo actual, int contador, double suma) {
        if (actual == null) {
            return contador == 0 ? 0 : suma / contador;
        }
        Materia materia = (Materia) actual.dato;
        return calcularPromedioRecursivo(actual.siguiente, contador + 1, suma + materia.getCalificacion());
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public String toString() {
        return "Materia: " + nombre + 
               " - Código: " + codigo + 
               " - Profesor: " + (profesor != null ? profesor.getNombre() : "Sin profesor") + 
               " - Calificación: " + calificacion;
    }
}
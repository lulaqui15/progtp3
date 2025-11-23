public class Persona {
    protected String nombre;
    protected String apellido;
    protected int edad;
    protected String documento ;

    public Persona(String nombre, String apellido, int edad, String documento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.documento = documento;
    }
    public String getNombre() {
        return nombre;
    } 
    public String getApellido() {
        return apellido;
    }
    public int getEdad() {
        return edad;
    }
    public String getDocumento() {
        return documento;
    }
    public String toString() {
        return "Nombre: " + nombre + ", Apellido: " + apellido + ", Edad: " + edad + ", Documento: " + documento;
    }
}
public class Universidad {
    private String nombre;
    private String direccion;
    private ListaEnlazada miembros;  

    public Universidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.miembros = new ListaEnlazada();
    }

    public void agregarMiembro(MiembroUniversidad miembro) {
        miembros.agregar(miembro);
    }

    public void listarMiembros() {
        for (int i = 0; i < miembros.tamaño(); i++) {
            MiembroUniversidad miembro = (MiembroUniversidad) miembros.obtener(i);
            System.out.println(
                "Miembro " + (i + 1) + ": " +
                miembro.obtenerRol() +
                " - Información: " + miembro.obtenerInformacion()
            );
        }
    }

    public void mostrarInfoUniversidad() {
        System.out.println("Universidad: " + nombre + " - Dirección: " + direccion);
    }
}
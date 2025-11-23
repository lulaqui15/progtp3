public class GestorInscripciones {
    private Cola solicitudesPendientes;

    public GestorInscripciones() {
        this.solicitudesPendientes = new Cola();
    }

    public void agregarSolicitud(SolicitudInscripcion solicitud) {
        solicitudesPendientes.insertar(solicitud);
        System.out.println("Nueva solicitud agregada: " + solicitud);
        
    }

    
    public SolicitudInscripcion procesarSiguienteSolicitud() {
        if (solicitudesPendientes.estaVacia()) {
            System.out.println("No hay solicitudes pendientes para procesar.");
            return null;
        }
        SolicitudInscripcion solicitud = (SolicitudInscripcion) solicitudesPendientes.quitar();
        System.out.println("Procesando solicitud: " + solicitud);
        return solicitud;
    }

    
    public void procesarYAprobar() {
        SolicitudInscripcion solicitud = procesarSiguienteSolicitud();
        if (solicitud != null) {
            System.out.println("Solicitud aprobada: " + solicitud); 
        }
    }

    
    public void procesarYRechazar() {
        SolicitudInscripcion solicitud = procesarSiguienteSolicitud();
        if (solicitud != null) {}
        
    }


    public SolicitudInscripcion verSiguienteSolicitud() {
        if (solicitudesPendientes.estaVacia()) {
            System.out.println("No hay solicitudes pendientes.");
            return null;
        }
        return (SolicitudInscripcion) solicitudesPendientes.verFrente();
    }


    public int cantidadSolicitudesPendientes() {
        return solicitudesPendientes.tamaño();
    }

    public boolean haySolicitudesPendientes() {
        return !solicitudesPendientes.estaVacia();
    }

    
    public void mostrarEstado() {
        System.out.println("=== ESTADO DE INSCRIPCIONES ===");
        System.out.println("Solicitudes pendientes: " + cantidadSolicitudesPendientes());
    }
}
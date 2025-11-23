public class Main {
    public static void main(String[] args) {
        
        Universidad uni = new Universidad("UNViMe", "San Luis");

        Profesor prof1 = new Profesor("Marta", "Gómez", 45, "12345678", "Matemática");
        Profesor prof2 = new Profesor("Juan", "Martínez", 50, "87654321", "Física y Química");

        Materia mat1 = new Materia("Cálculo I", "MAT101", prof1, 8.5);
        Materia mat2 = new Materia("Física I", "FIS101", prof2, 7.0);
        Materia mat3 = new Materia("Química I", "QUI101", prof2, 6.5);

        mat1.setProfesor(prof1);

        Estudiante est1 = new Estudiante("Adriana", "Pérez", 21, "45871234", "Sistemas");
        Estudiante est2 = new Estudiante("Claudia", "Lucero", 31, "333334", "Psicologia");
        Estudiante est3 = new Estudiante("Carlos", "Ramírez", 22, "555555", "Ingeniería");

        est1.agregarMateria(mat1);
        est2.agregarMateria(mat1);

        uni.agregarMiembro(prof1);
        uni.agregarMiembro(prof2);
        uni.agregarMiembro(est1);
        uni.agregarMiembro(est2);
        uni.agregarMiembro(est3);

        System.out.println("===  LISTA DE MIEMBROS DE LA UNIVERSIDAD  ===");
        uni.listarMiembros();
        System.out.println();

        
        System.out.println("\n=== PRUEBA DE HISTORIAL DE CAMBIOS (PILA) ===");
        HistorialCambios historial = new HistorialCambios();


        System.out.println("\n1. Cambiando calificaciones...");
        mat1.cambiarCalificacion(9.0, est1.getDocumento(), historial);
        mat1.cambiarCalificacion(8.0, est2.getDocumento(), historial);
        mat2.cambiarCalificacion(7.5, est1.getDocumento(), historial);

        System.out.println("\nCantidad de cambios en historial: " + historial.cantidadCambios());

    
        System.out.println("\n2. Viendo último cambio:");
        CambioNota ultimoCambio = historial.verUltimoCambio();
        if (ultimoCambio != null) {
            System.out.println(ultimoCambio);
        }

    
        System.out.println("\n3. Deshaciendo cambios...");
        CambioNota cambioDesecho1 = historial.deshacerUltimoCambio();
        CambioNota cambioDesecho2 = historial.deshacerUltimoCambio();

        System.out.println("\nCambios restantes en historial: " + historial.cantidadCambios());


    
        System.out.println("\n\n=== PRUEBA DE GESTOR DE INSCRIPCIONES (COLA) ===");
        GestorInscripciones gestor = new GestorInscripciones();

        //  solicitudes de inscripción
        System.out.println("\n1. Agregando solicitudes...");
        SolicitudInscripcion sol1 = new SolicitudInscripcion(est3, mat2, "2025-01-15");
        SolicitudInscripcion sol2 = new SolicitudInscripcion(est3, mat3, "2025-01-16");
        SolicitudInscripcion sol3 = new SolicitudInscripcion(est1, mat2, "2025-01-17");

        gestor.agregarSolicitud(sol1);
        gestor.agregarSolicitud(sol2);
        gestor.agregarSolicitud(sol3);

        gestor.mostrarEstado();

    
        System.out.println("\n2. Ver siguiente solicitud:");
        SolicitudInscripcion siguiente = gestor.verSiguienteSolicitud();
        if (siguiente != null) {
            System.out.println(siguiente);
        }

    
        System.out.println("\n3. Procesando solicitudes...");
        SolicitudInscripcion solicitudProcesada = gestor.procesarSiguienteSolicitud();
        if (solicitudProcesada != null) {
 

        }

        solicitudProcesada = gestor.procesarSiguienteSolicitud();
        if (solicitudProcesada != null)

        gestor.mostrarEstado();

        
        System.out.println("\n4. Procesando última solicitud...");
        solicitudProcesada = gestor.procesarSiguienteSolicitud();
        if (solicitudProcesada != null)

        gestor.mostrarEstado();

        
        System.out.println("\n5. Intentando procesar sin solicitudes pendientes:");
        gestor.procesarSiguienteSolicitud();

        System.out.println("\n=== FIN DE PRUEBAS ===");
    }
} 
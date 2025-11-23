public class HistorialCambios {
    private Pila historial;

    public HistorialCambios() {
        this.historial = new Pila();
    }

    public void registrarCambio(CambioNota cambio) {
        historial.insertar(cambio);
        System.out.println("Cambio registrado: " + cambio);
    }

    public CambioNota deshacerUltimoCambio() {
        if (historial.estaVacia()) {
            System.out.println("No hay cambios para deshacer.");
            return null;
        }
        CambioNota cambio = (CambioNota) historial.quitar();
        System.out.println("Deshaciendo cambio: " + cambio);
        return cambio;
    }

    public CambioNota verUltimoCambio() {
        if (historial.estaVacia()) {
            System.out.println("No hay cambios en el historial.");
            return null;
        }
        return (CambioNota) historial.verCima();
    }

    public boolean tieneHistorial() {
        return !historial.estaVacia();
    }

    public int cantidadCambios() {
        return historial.tamaño();
    }

    public void mostrarHistorial() {
        if (historial.estaVacia()) {
            System.out.println("El historial está vacío.");
            return;
        }
        System.out.println("=== HISTORIAL DE CAMBIOS ===");
        System.out.println("Total de cambios: " + historial.tamaño());
    }
}
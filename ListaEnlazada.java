public class ListaEnlazada {
    private Nodo cabeza;
    private int tamaño;

    public ListaEnlazada() {
        this.cabeza = null;
        this.tamaño = 0;
    }


    public void agregar(Object dato) {
        Nodo nuevoNodo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevoNodo;
        }
        tamaño++;
    }


    public Object obtener(int indice) {
        if (indice < 0 || indice >= tamaño) { 
        }
        Nodo actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    
    public int tamaño() {
        return tamaño;
    }

    
    public boolean estaVacia() {
        return tamaño == 0;
    }

    
    public Object[] convertirAArray() {
        
        int tamaño = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            tamaño++;
            actual = actual.siguiente;
        }
        
        
        Object[] array = new Object[tamaño];
        
        
        actual = cabeza;
        int indice = 0;
        while (actual != null) {
            array[indice] = actual.dato;
            actual = actual.siguiente;
            indice++;
        }
        
        return array;
    }

    public static ListaEnlazada convertirArrayALista(Object[] array) {
        ListaEnlazada nuevaLista = new ListaEnlazada();
        
        for (int i = 0; i < array.length; i++) {
            nuevaLista.agregar(array[i]);
        }
        
        return nuevaLista;
    }


    public Nodo getCabeza() {
        return cabeza;
    }
}
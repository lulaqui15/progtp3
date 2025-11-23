public class Pila {
    private Nodo cima;
    private int tamaño;

    public Pila() {
        this.cima = null;
        this.tamaño = 0;
    }

   
    public void insertar(Object dato) {
        Nodo nuevoNodo = new Nodo(dato);
        nuevoNodo.siguiente = cima;
        cima = nuevoNodo;
        tamaño++;
    }

    public Object quitar() {
        if (estaVacia()) {
            return null;
        }
        Object dato = cima.dato;
        cima = cima.siguiente;
        tamaño--;
        return dato;
    }

  
    public Object verCima() {
        if (estaVacia()) {
            return null;
        }
        return cima.dato;
    }

    public boolean estaVacia() {
        return cima == null;
    }

   
    public int tamaño() {
        return tamaño;
    }
}
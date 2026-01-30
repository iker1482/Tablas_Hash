


public class NodoDo <T>{
        private T dato;
    private NodoDo<T> sig;
    private NodoDo<T> ant;

    // Al construir un objeto tipo Nodo, éste no referencia a ningún otro nodo.
    public NodoDo() {
        sig = null;
        ant=null;
    }

    // Se construye un objeto, asignándole valor al dato.
    public NodoDo(T dato) {
        this.dato = dato;
        sig = null;
        ant=null;
    }

    // Regresa el dato almacenado.
    public T getDato() {
        return dato;
    }

    // Regresa la dirección del nodo a quien referencia.
    public NodoDo<T> getSig() {
        return sig;
    }

    // Asigna un nuevo valor al dato.
    public void setDato(T dato) {
        this.dato = dato;
    }

    /* Asigna la dirección de un nodo, de tal manera que ahora el nodo que invoca
     * al método referencia a otro nodo.
     */
    public void setSig(NodoDo<T> sig) {
        this.sig = sig;
    }

    public NodoDo<T> getAnt() {
        return ant;
    }

    public void setAnt(NodoDo<T> ant) {
        this.ant = ant;
    }

    // Regresa en forma de cadena el dato almacenado.
    public String toString() {
        return "Dato: " + dato;
    }
   
}
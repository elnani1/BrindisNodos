public class nodo {
    int dato;
    nodo siguiente; //es de tipo nodo porque el siguiente elemento también es un nodo XD

    nodo(int dato) {
        this.dato = dato;
        siguiente = null; //lo inicializo en null porque cuando creo un nodo nuevo, aún no apunta a nada
    }
}

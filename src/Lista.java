public class Lista {
    nodo cabeza;

    Lista() {
        cabeza = null;
    }

    public void insertar(int dato) {
        nodo nuevo = new nodo(dato); //crea
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    public void imprimir() {
        nodo actual = cabeza;

        while (actual != null) {
            System.out.print(actual.dato + "->");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }

    public int imprimirTamaño() {
        int contador = 0;
        nodo actual = cabeza;

        while(actual != null) {
            contador++;
            actual = actual.siguiente;
        }
        return contador;
    }

    public nodo encontrarNodo(int valor){
        nodo actual = cabeza;

        while (actual != null) {
            if(actual.dato == valor){
                return actual;
            }
            actual = actual.siguiente;
        }
        return null;
    }
}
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

    public int encontrarValorEnPosicion(int posicion) {
        nodo actual = cabeza;
        int contador = 0;

        while(actual != null) {
            if(contador == posicion){ //se encontró la posición
                return actual.dato; //devuelve el dato del nodo en el que está
            }
            contador++; //si no, incrementa y va al siguiente
            actual = actual.siguiente;
        }
        return -1; //la posición no existe
    }

    public void cambiarNodo(int valorViejo, int valorNuevo) { //se ingresan dos valores, el que se quiere cambiar y con el que se va a sobrescribir
        nodo encontrado = encontrarNodo(valorViejo); //se le da valor al nodo encontrado con el metodo y el parámetro del nodo al que se quiere llegar

        if(encontrado != null){
            encontrado.dato = valorNuevo; //sobrescribe el dato con el nuevo(previamente ingresado)
        }else {
            System.out.println("Nodo no encontrado");
        }
    }

    public void borrarNodo(int valor) {
        if(cabeza == null){
            System.out.println("Lista vacia");
            return;
        }

        if(cabeza.dato == valor){ //si el dato de la variable cabeza es igual al valor ingresado previamente
            cabeza = cabeza.siguiente; //entonces se borra el primer nodo
            return;
        }

        nodo anterior = cabeza; //enmedio o al final xd

        while(anterior.siguiente != null){
            if(anterior.siguiente.dato == valor){
                anterior.siguiente = anterior.siguiente.siguiente; //se borra el de enmedio
                return;
            }
            anterior = anterior.siguiente;
        }
        System.out.println("Nodo no encontrado");
    }
}
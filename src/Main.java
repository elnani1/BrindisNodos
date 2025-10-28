import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Lista lista = new Lista();
        int opcion;

        do {
            System.out.println("\n=== MENU LISTA ===");
            System.out.println("1. Insertar Nodo");
            System.out.println("2. Encontrar Nodo");
            System.out.println("3. Cambiar Nodo");
            System.out.println("4. Encontrar valor en posicion de Nodo");
            System.out.println("5. Borrar Nodo");
            System.out.println("6. Imprimir tamaño de lista");
            System.out.println("7. Imprimir lista");
            System.out.println("8. Salir");
            System.out.println("Selecciona una opcion: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese nuevo dato: ");
                    lista.insertar(scanner.nextInt());
                    System.out.println("Espere...");
                    System.out.println("Insertado con éxito.");
                    break;

                case 2:
                    System.out.println("Ingrese el valor del nodo: ");
                    nodo resultado = lista.encontrarNodo(scanner.nextInt());
                    System.out.println("Buscando...");

                    if (resultado != null) {
                        System.out.println("El valor del nodo es: " + resultado.dato);
                    } else {
                        System.out.println("El valor del nodo no existe");
                    }
                    break;

                case 3:
                    System.out.println("Ingrese el valor a cambiar: ");
                    int valorViejo = scanner.nextInt();

                    System.out.println("Ingrese el nuevo valor: ");
                    int valorNuevo = scanner.nextInt();

                    lista.cambiarNodo(valorViejo, valorNuevo);

                    System.out.println("Nodo cambiado con éxito.");
                    break;

                case 4:
                    System.out.println("Ingresa la posicion: ");
                    int posicion = scanner.nextInt();
                    System.out.println("Buscando...");

                    int valorEncontrado = lista.encontrarValorEnPosicion(posicion);

                    if (valorEncontrado != -1) {
                        System.out.println("El valor en la posicion " + posicion + " es: " + valorEncontrado);
                    } else {
                        System.out.println("La posicion no existe.");
                    }
                    break;

                case 5:
                    System.out.println("Ingresa el valor del nodo a borrar: ");
                    int valorBorrado = scanner.nextInt();
                    lista.borrarNodo(valorBorrado);
                    break;

                case 6:
                    int tamaño = lista.imprimirTamaño();
                    System.out.println("El tamaño de la lista es: " + tamaño);
                    break;

                case 7:
                    lista.imprimir();
                    break;
            }
        }while(opcion != 8);
    }
}
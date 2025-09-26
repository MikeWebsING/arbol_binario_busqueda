/*
 * Proyecto: Implementación de Árbol Binario de Búsqueda (BST)
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que demuestra la implementación de un Árbol Binario de Búsqueda para la gestión de herramientas.
 */
package pkg23630159_22;

import java.util.Scanner;

public class Main {

    static ArbolBinario Arbol = new ArbolBinario();
    static Scanner num = new Scanner(System.in);
    static Scanner cad = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("Menu de opciones:");
            System.out.println("1. Agregar herramienta (Insertar nodo)");
            System.out.println("2. Imprimir In Orden");
            System.out.println("3. Imprimir Pre Orden");
            System.out.println("4. Imprimir Post Orden");
            System.out.println("5. Buscar herramienta");
            System.out.println("6. Eliminar herramienta (Eliminar nodo)");
            System.out.println("7. Salir");
            opcion = num.nextInt();

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Codigo: ");
                        int codigo = num.nextInt();
                        System.out.print("Nombre: ");
                        String nombre = cad.nextLine();
                        System.out.print("Cantidad: ");
                        int existencia = num.nextInt();
                        System.out.print("Precio: ");
                        float precio = num.nextFloat();
                        System.out.print("Especificacion: ");
                        String espec = cad.nextLine();
                        Herramienta x = new Herramienta(codigo, nombre, espec, existencia, precio);
                        Arbol.AgregarNodo(x);
                        System.out.println("Herramienta agregada con exito.\n");
                        break;
                    case 2:
                        if (Arbol.Vacio()) {
                            System.out.println("El arbol esta vacio.\n");
                        } else {
                            StringBuilder sb = new StringBuilder();
                            Arbol.InOrden(Arbol.Raiz, sb);
                            System.out.println(sb.toString());
                        }
                        break;
                    case 3:
                        if (Arbol.Vacio()) {
                            System.out.println("El arbol esta vacio.\n");
                        } else {
                            StringBuilder sb = new StringBuilder();
                            Arbol.PreOrden(Arbol.Raiz, sb, true);
                            System.out.println(sb.toString());
                        }
                        break;
                    case 4:
                        if (Arbol.Vacio()) {
                            System.out.println("El arbol esta vacio.\n");
                        } else {
                            StringBuilder sb = new StringBuilder();
                            Arbol.PostOrden(Arbol.Raiz, sb);
                            System.out.println(sb.toString());
                        }
                        break;
                    case 5:
                        System.out.print("Codigo de la herramienta a buscar:\n ");
                        int Referencia = num.nextInt();
                        Herramienta Esta = Arbol.BuscarNodo(Referencia);
                        if (Esta != null) {
                            StringBuilder sbBuscar = new StringBuilder();
                            sbBuscar.append(String.format("%-10s %-20s %-12s %-10s %-25s\n", "Codigo", "Nombre", "Existencia", "Precio", "Especificacion"));
                            sbBuscar.append("----------------------------------------------------------------------------------------------------------\n");
                            sbBuscar.append(String.format("%-10d %-20s %-12d %-10.2f %-25s\n", Esta.Codigo, Esta.Nombre, Esta.Existencia, Esta.Precio, Esta.Especificacion));
                            System.out.println(sbBuscar.toString());
                        } else {
                            System.out.println("Herramienta no encontrada.\n");
                        }
                        break;
                    case 6:
                        System.out.print("Codigo de la herramienta a eliminar: ");
                        int CodigoAE = num.nextInt();
                        boolean Eliminado = Arbol.Eliminar(CodigoAE);
                        if (Eliminado) {
                            System.out.println("Herramienta eliminada con exito.\n");
                        } else {
                            System.out.println("No se encontro la herramienta para eliminar.\n");
                        }
                        break;
                    case 7:
                        System.out.println("Hora de ir por las cahuamas");
                        break;
                    default:
                        System.out.println("Opcion no valida. Por favor, elige una opcion entre 1 y 6.\n");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: Entrada invalida. " + e.getMessage());
            }
        } while (opcion != 7);
    }
}

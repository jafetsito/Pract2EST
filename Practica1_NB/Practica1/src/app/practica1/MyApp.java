package app.practica1;

import datos.practica1.Nota;
import datos.practica1.Archivo;

import java.time.LocalDate;
import java.util.Scanner;

public class MyApp {

    static final int MAX=500; // Se utiliza para indicar el máximo de notas permitidas
    static Nota notas[]= new Nota[MAX]; // Es el catalogo de notas
    static int i=-1; // Tiene la cantidad de notas en el catalogo
    
    static final String ARCHIVO = "items.txt";
    static final Scanner SC = new Scanner(System.in);

   /*
         leerArchivo: Se encarga de leer el archivo donde estan las notas, si no existe el archivo no lee nada
         y la aplicación inicia el catalogo de notas en -1 (indica que hay 0 notas)
    */
    static void leeArchivo(){
        String[] items=Archivo.leeArchivo("items.txt");
        if (items!=null){
            for(String linea : items){
                try {
                    String[] partes = linea.split(",", 4);
                    if (partes.length < 3) continue;
                    
                    int numero = Integer.parseInt(partes[0].trim());
                    String titulo = partes[1].trim();
                    LocalDate fecha = LocalDate.parse(partes[2].trim());
                    String texto = (partes.length >= 4) ? partes[3] : "";
                    
                    Nota n = new Nota(numero, titulo, fecha, texto);
                    if(i + 1 < MAX){
                        notas[++i] = n;
                    } else {
                        System.err.println("Se alcanzó el máximo de notas al leer el archivo.");
                        break;
                    }
                } catch (Exception e){
                    System.err.println("Línea inválida en archivo (se omite): " + linea);
                }       
            }
        }
    }
    /*
        guardaArchivo: Cuando la aplicación termina, el catalogo de notas se guarda en un archivo para cuando se vuelva
        a abrir la aplicación las notas anteriores esten presentes
     */
    static void guardaArchivo(){
        if(i>=0) {
            String[] lineas = new String[i + 1];
            for(int k=0;k<=i;k++){
                lineas[k]=notas[k].toString();
            }
            Archivo.escribeArchivo(ARCHIVO, lineas);
        } else {
            Archivo.escribeArchivo(ARCHIVO, new String[0]);
        }
    }
    /*
         run(): metodo que deben terminar para que presente un menú con las opciones
             1.- Agregar nueva nota
             2.- Modifique una nota
             3.- Mueste el listado de notas
             4.- Muestre una nota en particular
             5.- Muestre la cantidad de notas existentes
             6.- Salir del programa
     */
    
    static void imprimirMenu(){
        System.out.println("\n===== GESTOR DE NOTAS =====");
        System.out.println("1) Agregar nueva nota");
        System.out.println("2) Modificar el texto de una nota (por número)");
        System.out.println("3) Listar todas las notas");
        System.out.println("4) Mostrar una nota en particular (por número)");
        System.out.println("5) Mostrar la cantidad de notas");
        System.out.println("6) Salir y guardar");
        System.out.print("Elige una opción: ");
    }
    
    static int leerEntero(String prompt){
        while (true) {
            System.out.print(prompt);
            String linea = SC.nextLine();
            try {
                return Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debe ser un número entero.");
            }
        }
    }
    
    static String leerLinea(String prompt, boolean allowEmpty){
        while (true) {
            System.out.print(prompt);
            String linea = SC.nextLine();
            if (allowEmpty || !linea.trim().isEmpty()) return linea;
            System.out.println("No puede estar vacío. Intenta de nuevo.");
        }
    }
    
    static Nota buscarPorNumero(int numero){
        for (int k = 0; k <= i; k++) {
            if (notas[k].getNumero() == numero) return notas[k];
        }
        return null;
    }
    
    static void agregarNota(){
        if (i + 1 >= MAX) {
            System.out.println("No se pueden agregar más notas (capacidad llena).");
            return;
        }
        String titulo = leerLinea("Título: ", false);
        // La fecha de creación será hoy:
        LocalDate fecha = LocalDate.now();
        String texto = leerLinea("Texto de la nota: ", true);

        Nota n = new Nota(titulo, fecha, texto);
        notas[++i] = n;

        System.out.println("Nota agregada con número: " + n.getNumero());
    }

    /** Opción 2: Modificar una nota por número (solo el texto). */
    static void modificarNota(){
        int numero = leerEntero("Número de la nota a modificar: ");
        Nota n = buscarPorNumero(numero);
        if (n == null) {
            System.out.println("No existe una nota con el número " + numero + ".");
            return;
        }
        System.out.println("Nota actual:");
        System.out.println("[" + n.getNumero() + "] " + n.getTitulo() + " (" + n.getFecha() + ")");
        System.out.println("Texto: " + n.getTexto());

        String nuevoTexto = leerLinea("Nuevo texto (deja vacío para cancelar): ", true);
        if (nuevoTexto.trim().isEmpty()) {
            System.out.println("Modificación cancelada.");
            return;
        }
        n.setTexto(nuevoTexto);
        System.out.println("Texto actualizado correctamente.");
    }

    /** Opción 3: Listar todas las notas (resumen). */
    static void listarNotas(){
        if (i < 0) {
            System.out.println("No hay notas registradas.");
            return;
        }
        System.out.println("\n--- Listado de notas (" + (i + 1) + ") ---");
        for (int k = 0; k <= i; k++) {
            Nota n = notas[k];
            System.out.println("[" + n.getNumero() + "] " + n.getTitulo() + " (" + n.getFecha() + ")");
        }
    }

    /** Opción 4: Mostrar una nota en particular por número (con texto completo). */
    static void mostrarNota(){
        int numero = leerEntero("Número de la nota a mostrar: ");
        Nota n = buscarPorNumero(numero);
        if (n == null) {
            System.out.println("No existe una nota con el número " + numero + ".");
            return;
        }
        System.out.println("\n--- Nota [" + n.getNumero() + "] ---");
        System.out.println("Título: " + n.getTitulo());
        System.out.println("Fecha : " + n.getFecha());
        System.out.println("Texto : " + n.getTexto());
    }
    
    static void cantidadNotas(){
        System.out.println("Cantidad de notas: " + (i + 1));
    }
    
    static void run(){
        leeArchivo();
        int opcion;
        do{
            imprimirMenu();
            String linea = SC.nextLine().trim();
            // Validación simple de opción
            try {
                opcion = Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1: agregarNota(); break;
                case 2: modificarNota(); break;
                case 3: listarNotas(); break;
                case 4: mostrarNota(); break;
                case 5: cantidadNotas(); break;
                case 6: System.out.println("Guardando y saliendo..."); break;
                default: System.out.println("Opción inválida. Intenta de nuevo."); break;
            }
        } while(opcion != 6);

        guardaArchivo();
        System.out.println("¡Hasta luego!");
    }
    /*
          main(): metodo principal que invoca solo a run()
     */
    public static void main(String[] args) {
       run();
    }
}

package Flotantes;
/**
 *
 * @author Jafetsito
 */
import java.util.Scanner;

public class ContarFlotantes {
    
    public int Contar(float[] arreglo, float X){
        int contador = 0;
        for (float valor : arreglo) {
            if (valor == X) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el tamano del arreglo: ");
        int n = sc.nextInt();
        float[] arreglo = new float[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el elemento " + i + ": ");
            arreglo[i] = sc.nextFloat();
        }

        System.out.print("Ingrese el numero a buscar: ");
        float x = sc.nextFloat();

        ContarFlotantes obj = new ContarFlotantes();
        int cantidad = obj.Contar(arreglo, x);

        System.out.println("El numero " + x + " aparece " + cantidad + " veces en el arreglo.");
    }
    
}

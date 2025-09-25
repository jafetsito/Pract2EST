package ChaquirasColores;
/**
 *
 * @author Jafetsito
 */
import java.util.Arrays;

public class Chaquiras {
    
    public int[] ordenaChaquiras(int[] arreglo){
        int[] contadores = new int[6];
        int n = arreglo.length;

        for (int color : arreglo) {
            if (color >= 1 && color <= 5) {
                contadores[color]++;
            }
        }
        
        int[] resultado = new int[n];
        int index = 0;

        boolean hayColores = true;
        while (hayColores) {
            hayColores = false;
            for (int color = 1; color <= 5; color++) {
                int cantidad = Math.min(2, contadores[color]);
                for (int i = 0; i < cantidad; i++) {
                    resultado[index++] = color;
                }
                contadores[color] -= cantidad;
                if (contadores[color] > 0) {
                    hayColores = true;
                }
            }
        }
        return resultado; 
    }

    public static void main(String[] args) {
        int[] arreglo = {1,5,4,5,3,3,2,1,1,2,3,4,4,3,3,2,2,5,5,5,1,1,2,3,4,5,3,3,2,1};

        Chaquiras obj = new Chaquiras();
        int[] resultado = obj.ordenaChaquiras(arreglo);

        System.out.println("Arreglo original: " + Arrays.toString(arreglo));
        System.out.println("Arreglo organizado: " + Arrays.toString(resultado));
    }
    
}

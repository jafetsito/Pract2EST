package ContarPares;
/**
 *
 * @author Jafetsito
 */
import java.util.Scanner;

public class ContarNumerosPares {
    public int ContarNumerosPares(int numero){
        int contador = 0;
        int n = Math.abs(numero);
        
        while (n > 0) {
            int digito = n % 10;
            if (digito % 2 == 0) {
                contador++;
            }
            n /= 10;
        }
        return contador;
    }    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numero = sc.nextInt();

        // Crear un objeto para usar el método
        ContarNumerosPares obj = new ContarNumerosPares();
        int pares = obj.ContarNumerosPares(numero);

        System.out.println("El numero " +numero+" tiene "+ pares+" digitos pares"); 
    }
    
}

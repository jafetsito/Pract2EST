package NumeroCapicua;
/**
 *
 * @author Jafetsito
 */
import java.util.Scanner;
public class Capicua {
    public boolean esCapicua(int numero){
        int n = Math.abs(numero);
        int original = n;
        int invertido = 0;

        while (n > 0) {
            int digito = n % 10;
            invertido = invertido * 10 + digito;
            n /= 10;
        }
        return original == invertido;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero entero: ");
        int numero = sc.nextInt();

        Capicua obj = new Capicua();
        boolean resultado = obj.esCapicua(numero);

        if (resultado) {
            System.out.println("El numero " + numero + " es capicua");
        } else {
            System.out.println("El numero " + numero + " NO es capicua");
        }
        
    }
    
}

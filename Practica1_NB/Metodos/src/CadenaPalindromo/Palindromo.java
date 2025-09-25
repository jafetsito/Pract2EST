package CadenaPalindromo;
/**
 *
 * @author Jafetsito
 */

import java.util.Scanner;
public class Palindromo {

    public boolean esPalindromo(String cadena){
        String original = cadena.replaceAll("\\s+", "").toLowerCase();
        String invertida = new StringBuilder(original).reverse().toString();
        return original.equals(invertida);
    }
    
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.print("Ingrese una cadena: ");
        String texto = sc.nextLine();

        Palindromo obj = new Palindromo();
        boolean resultado = obj.esPalindromo(texto);

        if (resultado) {
            System.out.println("La cadena es un palíndromo.");
        } else {
            System.out.println("La cadena NO es un palíndromo.");
        }
        
    }
    
}

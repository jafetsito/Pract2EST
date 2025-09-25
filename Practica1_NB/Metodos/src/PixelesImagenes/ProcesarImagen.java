package PixelesImagenes;
/**
 *
 * @author Jafetsito
 */
import java.util.Set;
import java.util.HashSet;

public class ProcesarImagen {
    
    public int[] coloresUnicos(Imagen imagen){
        Set<Integer> conjunto = new HashSet<>();
        
        for (int color : imagen.getPixeles()) {
            conjunto.add(color); 
        }
        
        int[] resultado = new int[conjunto.size()];
        int index = 0;
        for (int color : conjunto) {
            resultado[index++] = color;
        }
        return resultado;
            
    }
    
    
    public static void main(String[] args) {
        int[] pixeles = {
            0xFF0000, 0x00FF00, 0x0000FF,
            0xFF0000, 0x00FF00, 0xFFFFFF,
            0x000000, 0xFFFFFF, 0xFF0000
        };
        
        Imagen imagen = new Imagen(3, 3, pixeles);
        ProcesarImagen obj = new ProcesarImagen();

        int[] colores = obj.coloresUnicos(imagen);

        System.out.println("Colores únicos en la imagen:");
        for (int color : colores) {
            System.out.printf("#%06X ", color);
        }
    }
    
}

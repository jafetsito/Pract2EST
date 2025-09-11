package datos.practica1;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Archivo {

   public static String[] leeArchivo(String archivo){
       List<String> listaDeLineas = new ArrayList<>();
       try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
           String linea;
           while ((linea = br.readLine()) != null) {
               listaDeLineas.add(linea);
           }
       } catch (IOException e) {
           e.printStackTrace();
       }
       // Convierte la lista dinámica a un arreglo estático
       return listaDeLineas.toArray(new String[0]);
    }

    public static void escribeArchivo(String archivo,String[] items){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (String linea : items) {
                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

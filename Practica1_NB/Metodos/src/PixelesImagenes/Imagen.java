package PixelesImagenes;
/**
 *
 * @author Jafetsito
 */
public class Imagen {
    private int renglones;
    private int columnas;
    private int[] pixeles;
    
    public Imagen(int renglones, int columnas, int[] pixeles) {
        this.renglones = renglones;
        this.columnas = columnas;
        this.pixeles = pixeles;
    }
    
    public int[] getPixeles() {
        return pixeles;
    }

    public int getRenglones() {
        return renglones;
    }

    public int getColumnas() {
        return columnas;
    }

}

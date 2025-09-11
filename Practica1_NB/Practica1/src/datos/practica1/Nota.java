package datos.practica1;
import java.time.LocalDate;
import java.util.Objects; 

public class Nota implements Comparable<Nota> {
    private int numero;
    private String titulo;
    private LocalDate fecha;
    private String texto;

    public static int i=1;

    public Nota(String titulo, LocalDate fecha, String texto) {
        this.numero = Nota.i++;
        this.titulo = titulo;
        this.fecha = fecha;
        this.texto = texto;
        
    }
    
    public Nota(int numero, String titulo, LocalDate fecha, String texto) {
        this.numero = numero;
        this.titulo = titulo;
        this.fecha = fecha;
        this.texto = texto;
    }


    public int getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true; 
        if(!(obj instanceof Nota ))
            return false;
        Nota other = (Nota) obj;
        return this.numero == other.numero;
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(numero); 
    }

    @Override
    public String toString() {
        String textoPlano = (texto == null) ? "" : texto.replace("\n", " ").replace("\r", " ");
        String tituloPlano = (titulo == null) ? "" : titulo.replace("\n", " ").replace("\r", " ");
        return titulo + "," + fecha + "," + texto;
    }

    @Override
    public int compareTo(Nota o) {
        return Integer.compare(this.numero, o.numero);
    }
}

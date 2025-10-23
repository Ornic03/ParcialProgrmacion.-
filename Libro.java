public class Libro 
    extends Publicacion
{
    private String autor;

    public Libro(String codigo, String titulo, int añoPublicacion, String autor)
    {
        super(codigo,titulo, añoPublicacion);
        this.autor = autor;
    }
    @Override
    public String mostrarDatos()
    {
        return "Libro: " + getTitulo() + "- AñoPublicado: " + getAñoPublicacion() + "- Autor: " + this.autor;
    }
}

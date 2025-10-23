public class Revista 
    extends Publicacion
{
    private int numeroEdicion;

    public Revista(String codigo, String titulo, int añoPublicacion, int numeroEdicion)
    {
        super(codigo, titulo, añoPublicacion);
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public String mostrarDatos()
    {
        return "Revista: " + getTitulo() + "- AñoPublicado: " + getAñoPublicacion() + "Edicion Nº: " + this.numeroEdicion;
    }
}

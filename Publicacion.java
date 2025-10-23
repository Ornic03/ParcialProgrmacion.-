public class Publicacion 
{
    private String codigo;
    private String titulo;
    private int añoPublicacion;
    
    public Publicacion(String codigo, String titulo, int añoPublicacion)
    {
        this.codigo = codigo;
        this.titulo = titulo;
        this.añoPublicacion = añoPublicacion;
    }

    public String getCodigo()
    {
        return this.codigo;
    }
    public void setCodigo(String nuevoCodigo)
    {
        this.codigo = nuevoCodigo;
    }

    public String getTitulo()
    {
        return this.titulo;
    }
    public void setTitulo(String nuevoTitulo)
    {
        this.titulo = nuevoTitulo;
    }

    public int getAñoPublicacion()
    {
        return this.añoPublicacion;
    }
    public void setAñoPublicacion(int nuevoAñoPublicacion)
    {
        this.añoPublicacion = nuevoAñoPublicacion;
    }

    public String mostrarDatos()
    {
        return "Publicacion: " + this.codigo + "- Titulo: " + this.titulo + "- AñoPublicado: " + this.añoPublicacion;
    }
}

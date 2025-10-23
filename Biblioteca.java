public class Biblioteca 
{
    public void ordenarPorAño(Publicacion[]lista)
    {
        for(int i = 0; i < lista.length -1; i++)
        {
            for(int j = 0; j <lista.length -1; j++)
            {
                if(lista[j].getAñoPublicacion()> lista[j+1].getAñoPublicacion())
                {
                        Publicacion aux = lista[j];
                        lista[j] =lista [j+1];
                        lista[j+1] = aux;
                }
            }
            
        }
    }
    
    public Publicacion buscarPorTitulo(Publicacion[] lista, String tituloBuscado)
    {
        for(int i = 0; i < lista.length; i++)
        {
            if(lista[i].getTitulo().equals(tituloBuscado))
            {
                return lista[i];
            }
        }
        return null;
    }

}
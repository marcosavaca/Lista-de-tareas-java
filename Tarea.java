public class Tarea {
private String titulo, descripcion;
private boolean completada;
    public Tarea(String titulo, String descripcion)
    {
    this.titulo=titulo;
    this.descripcion=descripcion;
    this.completada=false;
    }
    public String getTitulo()
    {
    return this.titulo;
    }
    public String SetTitulo(String titulo)
    {
    return this.titulo=titulo;
    }
    public String getDescripcion()
    {
    return this.titulo;
    }
    public String SetDescripcion(String descripcion)
    {
    return this.descripcion=descripcion;
    }
    public boolean isCompletada() {
        return this.completada;
    }
    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
    public void mostrar()
    {
    if(this.completada){
    System.out.println("[X] "+this.titulo);
    }
    else
    {
    System.out.println("[] "+this.titulo);
    }
    System.out.println("Descripcion: "+this.descripcion);
    }
    public boolean buscar(String texto, String textotarea)
    {
      if(texto.equals(textotarea))
        {
        return true;
        }
        else
        {
        return false;
        }

         
    }

}

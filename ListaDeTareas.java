import java.util.ArrayList;

public class ListaDeTareas {
 private  ArrayList<Tarea> tareas;

    public ListaDeTareas()
    {
    this.tareas= new ArrayList<>();
    }
    public void agregarTarea(Tarea t)
    {
     this.tareas.add(t);
    }
    public void marcarComoCompletada(int indice)
    {
    this.tareas.get(indice).setCompletada(true);
    }
    public void mostrarTodas()
    {
    for(int i=0;i<this.tareas.size();i++)
        { 
        this.tareas.get(i).mostrar();
        }
    }
    public int buscarPorTitulo(String titulo)
    {
    for(int i=0;i<this.tareas.size();i++)
        { 
        if (this.tareas.get(i).buscar(titulo, tareas.get(i).getTitulo()))
            {
          return i;  
        }
        }
        return -1;
    }
    public void eliminarTarea(int indice)
    {
        for(int i=0;i<this.tareas.size();i++)
        { 
        if(indice==i)
        {
        tareas.remove(indice);
        }
        }
    }

    public void DesnemarcarTarea(int indice)
    {
        for(int i=0;i<this.tareas.size();i++)
        { 
        if(i==indice)
            {
        tareas.get(i).setCompletada(false);
        }
        }
    }
}

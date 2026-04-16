import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
            final int INVALIDO=-1; // Para iterar sobre  el menu si se vuelve -1 termine el bucle.
             int  n=0,indice ;          // Para que ejecute el menu, indice que usaremos para eliminar, buscar, marcar,desenmarcar,etc.
             Scanner sc = new Scanner(System.in); // El cscaner para pedir datos a el usuario
           
     //Crear la lista de tareas:
        ListaDeTareas listaDeTareas=new ListaDeTareas();
      while(n!=INVALIDO)
      {
         System.out.println("Ingrese una opcion:");
         System.out.println("1 Agregar Tarea");
         System.out.println("2 Eliminar Tarea");
         System.out.println("3 Mostrar todas las tareas");
         System.out.println("4 Marcar como completada una tarea");
         System.out.println("5 Buscar Tarea");
         System.out.println("6 Desenmarcar una tarea");
         System.out.println("7 Salir");
         int opcion = sc.nextInt();
         sc.nextLine();
         switch (opcion) 
         {
            case 1:
               System.out.println("Ingrese el titulo de la tarea");
               String titulo=sc.nextLine();
               System.out.println("Ingrese la descripcions de la tarea");
               String descripcion=sc.nextLine();
               listaDeTareas.agregarTarea(new Tarea(titulo,descripcion));
               break;
            case 2:
               System.out.println("Ingrese el indice de la tarea a eliminar");
                indice=sc.nextInt();
                sc.nextLine();
                listaDeTareas.eliminarTarea(indice);
               break;
            case 3:
               listaDeTareas.mostrarTodas();
            break;
            case 4:
               System.out.println("Ingrese el indice de la tarea a marcar como completada");
               indice=sc.nextInt();
               sc.nextLine();
               listaDeTareas.marcarComoCompletada(indice);
               break;
            case 5:
               System.out.println("Ingrese el titulo de la tarea a buscar");
               String tituloBuscar=sc.nextLine();
               indice=listaDeTareas.buscarPorTitulo(tituloBuscar);
               if(indice!=-1) // Buscar por titulo devuelve -1 si no se encuentra la tarea, si no devuelve el indice de la tarea.
               {
                  System.out.println("Se ha encontrado la tarea y tiene el siguiente indice: " +indice);
               }
               else
               {
                     System.out.println("No se ha encontrado la tarea");
               }
               break;
            case 6:
               System.out.println("Ingrese el indice de la tarea a desenmarcar");
               indice=sc.nextInt();
               sc.nextLine();
               listaDeTareas.DesnemarcarTarea(indice);
               break;
            case 7:
               n=INVALIDO;
               break;
            default:
               System.out.println("Ingrese una opcion valida");
               break;
         }
      }
     

    }
}

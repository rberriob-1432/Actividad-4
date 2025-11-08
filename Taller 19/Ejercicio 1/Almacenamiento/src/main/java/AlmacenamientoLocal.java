import com.mycompany.almacenamiento.Almacenamiento;
public class AlmacenamientoLocal implements Almacenamiento {
    @Override
    public  void guardarArchivo(String nombre, String contenido){
        System.out.println("Guardando "+nombre +"de forma local");
    }

    @Override
  public void recuperarArchivo(String nombre){
        System.out.println("Recuperando" +nombre+"de forma local");
  }
}

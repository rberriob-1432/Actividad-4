import com.mycompany.almacenamiento.Almacenamiento;
public class AlmacenamientoNube implements Almacenamiento {
      @Override
    public  void guardarArchivo(String nombre, String contenido){
        System.out.println("Guardando"+ nombre+" en la nube ");
    }

    @Override
  public void recuperarArchivo(String nombre){
        System.out.println("Recuperando "+nombre+" de la nube");
  }  
}

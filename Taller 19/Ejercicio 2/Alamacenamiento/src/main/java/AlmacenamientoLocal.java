import com.mycompany.alamacenamiento.Almacenamiento;
public class AlmacenamientoLocal implements Almacenamiento {

    @Override
    public void guardarArchivo(String nombre, String contenido) {
        System.out.println("Guardando el archivo '" + nombre + "' en almacenamiento LOCAL...");
    }

    @Override
    public String recuperarArchivo(String nombre) {
        System.out.println("Recuperando el archivo " + nombre + " desde almacenamiento LOCAL...");
        return null;
    }
}

import com.mycompany.alamacenamiento.Almacenamiento;
public class AlmacenamientoNube implements Almacenamiento {
    @Override
    public void guardarArchivo(String nombre, String contenido) {
        System.out.println("Guardando el archivo '" + nombre + "' en la NUBE...");
    }
    @Override
    public String recuperarArchivo(String nombre) {
        System.out.println("Recuperando el archivo " + nombre + " desde la NUBE...");
        return null;
    }
}

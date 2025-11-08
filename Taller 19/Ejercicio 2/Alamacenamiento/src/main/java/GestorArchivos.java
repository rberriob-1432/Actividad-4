import com.mycompany.alamacenamiento.Almacenamiento;
public class GestorArchivos {

    private Almacenamiento almacenamiento;

    public GestorArchivos(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public void guardar(String nombre, String contenido) {
        almacenamiento.guardarArchivo(nombre, contenido);
    }

    public void leer(String nombre) {
        String contenido = almacenamiento.recuperarArchivo(nombre);
        System.out.println("Contenido obtenido: " + contenido);
    }
}

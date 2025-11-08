import com.mycompany.alamacenamiento.Almacenamiento;
public class Main {
    public static void main(String[] args) {
        // Usando almacenamiento local
        Almacenamiento local = new AlmacenamientoLocal();
        GestorArchivos gestorLocal = new GestorArchivos(local);
        gestorLocal.guardar("documento.txt", "Hola mundo");
        gestorLocal.leer("documento.txt");
        // Usando almacenamiento en la nube
        Almacenamiento nube = new AlmacenamientoNube();
        GestorArchivos gestorNube = new GestorArchivos(nube);
        gestorNube.guardar("foto.png", "imagen en bytes...");
        gestorNube.leer("foto.png");
    }
}

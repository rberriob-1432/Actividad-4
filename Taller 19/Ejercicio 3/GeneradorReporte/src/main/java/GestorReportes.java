import com.mycompany.generadorreporte.GeneradorReporte;
public class GestorReportes {
    private GeneradorReporte generador;

    public GestorReportes(GeneradorReporte generador) {
        this.generador = generador;
    }

    public void crearReporte(String contenido) {
        generador.generar(contenido);
    }
}
import com.mycompany.generadorreporte.GeneradorReporte;
public class ReporteExcel implements GeneradorReporte {
    @Override
    public void generar(String contenido) {
        System.out.println("Generando reporte EXCEL con contenido: " + contenido);
    }
}

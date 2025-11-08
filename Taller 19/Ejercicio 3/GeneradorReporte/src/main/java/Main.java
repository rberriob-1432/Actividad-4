import com.mycompany.generadorreporte.GeneradorReporte;
public class Main {
    public static void main(String[] args) {

        // PDF
        GeneradorReporte pdf = new ReportePDF();
        GestorReportes gestorPDF = new GestorReportes(pdf);
        gestorPDF.crearReporte("Datos del Q3: +12% crecimiento");

        // Excel
        GeneradorReporte excel = new ReporteExcel();
        GestorReportes gestorExcel = new GestorReportes(excel);
        gestorExcel.crearReporte("Inventario actualizado");
    }
}

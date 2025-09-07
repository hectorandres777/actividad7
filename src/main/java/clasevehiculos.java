import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

public class clasevehiculos {

    static class Vehiculo {
        public String mostrarTipo() {
            return "Tipo de vehículo: genérico";
        }
    }

    static class Moto extends Vehiculo {
        @Override
        public String mostrarTipo() {
            return "Tipo de vehículo: Moto";
        }
    }

    static class Auto extends Vehiculo {
        @Override
        public String mostrarTipo() {
            return "Tipo de vehículo: Auto";
        }
    }

    public static void main(String[] args) {
        Vehiculo[] dato = new Vehiculo[3];
        dato[0] = new Vehiculo();
        dato[1] = new Moto();
        dato[2] = new Auto();

        // lo qeue mostrare
        for (Vehiculo v : dato) {
            System.out.println(v.mostrarTipo());
        }

        // pdf
        try {
            String destino = "vehiculos.pdf";
            PdfWriter writer = new PdfWriter(destino);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("Registro de Vehículos:"));

            for (Vehiculo v : dato) {
                document.add(new Paragraph(v.mostrarTipo()));
            }

            document.close();
            System.out.println("PDF generado correctamente en: " + destino);
        } catch (Exception e) {
            System.out.println("Error al generar el PDF: " + e.getMessage());
        }
    }
}

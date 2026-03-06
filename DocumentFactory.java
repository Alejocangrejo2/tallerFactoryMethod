public class DocumentFactory {

    public static DocumentProcessor crearProcesador(String tipo){

        switch (tipo){

            case "Factura":
                return new FacturaProcessor();

            case "Contrato":
                return new ContratoProcessor();

            case "Reporte":
                return new ReporteProcessor();

            case "Certificado":
                return new CertificadoProcessor();

            case "Declaracion":
                return new DeclaracionProcessor();

            default:
                throw new IllegalArgumentException("Tipo no soportado");

        }

    }

}
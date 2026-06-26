package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {

        @Inject
        private FacturaService facturaService;

        @Inject
        private MailService mailService;

        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) throws Exception {

            // Factura factura = new Factura();
            // factura.setFecha(LocalDate.now());
            // factura.setNumero("001-001-0000002");
            // factura.setRuc("254582585988");

            // this.facturaService.guardarFactura(factura);

            // Mail mail = new Mail();
            // mail.setRemitente("ventas@empresa.com");
            // mail.setDestinatario("cliente@correo.com");
            // mail.setAsunto("Confirmacion de factura");
            // mail.setMensaje("Se ha generado correctamente la factura 001-001-0000002");
            // mail.setFechaEnvio(LocalDateTime.now());
            // mail.setLeido(Boolean.FALSE);

            // this.mailService.guardarMail(mail);

           Mail mailEncontrado = this.mailService.buscarPorAsunto("Confirmacion de factura");
           System.out.println("Asunto mail: " + mailEncontrado.getAsunto());
 
            // Reporte reporte = new Reporte();
            // reporte.setTitulo("Reporte de facturacion diaria");
            // reporte.setDescripcion("Resumen de facturas emitidas durante el dia");
            // reporte.setFechaGeneracion(LocalDate.now());
            // reporte.setTipo("DIARIO");
            // reporte.setEstado("GENERADO");
            // reporte.setTotalRegistros(1);

            // this.reporteService.guardarReporte(reporte);

               Reporte reporteEncontrado = this.reporteService.buscarPorTitulo("Reporte de facturacion diaria");
               System.out.println("Titulo reporte: " + reporteEncontrado.getTitulo());

            return 0;
        }
    }

}

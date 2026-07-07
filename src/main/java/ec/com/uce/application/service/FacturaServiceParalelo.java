package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.com.uce.application.service.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteServiceTarea reporteServiceTarea;

    @Inject
    private MailServiceTarea mailServiceTarea;

    @TiempoGuardar
    public void guardar(Factura factura) throws InterruptedException, ExecutionException {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.facturaRepositoryImpl.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte reporte = new Reporte();
        reporte.setTitulo("Area de Reportes");
        reporte.setDescripcion("Reporte de Factura");
        reporte.setFechaGeneracion(LocalDate.now());
        reporte.setEstado("Pendiente");
        reporte.setTipo("Factura Prueba");
        reporte.setFactura(factura);

        this.reporteServiceTarea.setReporte(reporte);
        // ReporteServiceTarea reporteServiceTarea = new ReporteServiceTarea(reporte);

        Future<?> futureReporte = executorService.submit(reporteServiceTarea);

        Mail mail = new Mail();
        mail.setAsunto("Reporte Generado");
        mail.setDestinatario("cetelloa:3@uce.edu.ec");
        mail.setMensaje("Generacion del reporte de factura");
        mail.setFactura(factura);

        this.mailServiceTarea.setMail(mail);

        Future<?> futureMail = executorService.submit(mailServiceTarea);

        futureReporte.get();

        futureMail.get();

        // Cerrar el ExecutorService después de enviar las tareas
        executorService.shutdown();

    }
}

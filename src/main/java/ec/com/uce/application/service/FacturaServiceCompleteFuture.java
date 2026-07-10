package ec.com.uce.application.service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import ec.com.uce.application.service.interceptor.AuditoriaProducto;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FacturaServiceCompleteFuture {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @AuditoriaProducto
    public void guardar(Factura factura) throws InterruptedException, ExecutionException {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.facturaRepositoryImpl.persist(factura);

        //////////////////////////

        Reporte reporte = new Reporte();
        reporte.setTitulo("Area de Reportes");
        reporte.setDescripcion("Reporte de Factura");
        reporte.setFactura(factura);
        CompletableFuture<Void> completableReporte = CompletableFuture
                .runAsync(() -> this.reporteService.guardarReporte(reporte));

        ///////////////////////////

        Mail mail = new Mail();
        mail.setAsunto("Reporte Generado");
        mail.setDestinatario("cetelloa:3@uce.edu.ec");
        mail.setMensaje("Generacion del reporte de factura");
        mail.setFactura(factura);

        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(() -> this.mailService.guardarMail(mail));

        // Espera hasta que las dos tareas/hilos de terminen
        CompletableFuture.allOf(completableReporte, completableMail).join();
    }

}

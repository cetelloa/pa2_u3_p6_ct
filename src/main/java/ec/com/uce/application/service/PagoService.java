package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Pago;
import ec.com.uce.infrastructure.repository.PagoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PagoService {

    @Inject
    private PagoRepositoryImpl pagoRepositoryImpl;

    @TiempoGuardar
    public void crearPago(Pago pago) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.pagoRepositoryImpl.persist(pago);
    }
}

package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Cliente;
import ec.com.uce.infrastructure.repository.ClienteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepositoryImpl clienteRepositoryImpl;

    @TiempoGuardar
    public void crearCliente(Cliente cliente) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.clienteRepositoryImpl.persist(cliente);
    }

}

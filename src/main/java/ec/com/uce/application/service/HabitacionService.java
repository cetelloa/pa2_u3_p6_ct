package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Habitacion;
import ec.com.uce.infrastructure.repository.HabitacionRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class HabitacionService {

    @Inject
    private HabitacionRepositoryImpl habitacionRepositoryImpl;

    @TiempoGuardar
    public void crearHabitacion(Habitacion habitacion) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.habitacionRepositoryImpl.persist(habitacion);
    }

}

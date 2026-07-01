package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.ReservaService;
import ec.com.uce.domain.model.Reserva;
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
    private ReservaService reservaService;

        @Override
        public int run(String... args) throws Exception {

            // Hilo -> Es la unidad mas pequeña de ejecucion dentro de un programa
            // Primera conclusion se ejecuta bajo un mismo hilo de manera secuencial
            // No requerimos que sea secuencial -> mejor que se ejecute en paralelo
            // Unicamente se aplica cuando ambas cosas no dependen una de la otra, es decir,
            // que no se requiera el resultado de una para ejecutar la otra

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo principal: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());

            Reserva reserva = new Reserva();
            reserva.setCodigo("#25486-85");
            reserva.setEstado("Reservada");
            reserva.setFechaReserva(LocalDate.now());

            this.reservaService.crearReserva(reserva);
            return 0;
        }
    }

}

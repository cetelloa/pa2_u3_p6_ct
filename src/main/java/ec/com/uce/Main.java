package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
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

            // Hilo -> Es la unidad mas pequeña de ejecucion dentro de un programa
            // Primera conclusion se ejecuta bajo un mismo hilo de manera secuencial
            // No requerimos que sea secuencial -> mejor que se ejecute en paralelo
            // Unicamente se aplica cuando ambas cosas no dependen una de la otra, es decir,
            // que no se requiera el resultado de una para ejecutar la otra

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo principal: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());

            Factura factura = new Factura();
            factura.setFecha(LocalDate.now());
            factura.setNumero("001-001-00000155");
            factura.setRuc("254582585891");
            this.facturaService.guardarFactura(factura);

            return 0;
        }
    }

}

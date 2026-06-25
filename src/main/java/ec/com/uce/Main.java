package ec.com.uce;

import ec.com.uce.application.service.FacturaService;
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

        @Override
        public int run(String... args) throws Exception {

            Factura factura = new Factura();
            factura.setFecha(java.time.LocalDate.now());
            factura.setNumero("001-001-0000002");
            factura.setRuc("254582585988");

            this.facturaService.guardarFactura(factura);

            // Factura fac = this.facturaService.buscarPorId(1);

            // System.out.println("Numero factura: " + fac.getNumero());

            return 0;
        }
    }

}

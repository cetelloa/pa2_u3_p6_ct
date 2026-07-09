package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {

        @Inject
        private ReporteService reporteService;

        @Inject
        private FacturaRepositoryImpl facturaRepositoryImpl;

        @Override
        @Transactional
        public int run(String... args) throws Exception {

            Factura factura = new Factura();
            factura.setFecha(LocalDate.now());
            factura.setNumero("F-001");
            factura.setRuc("9999999999001");
            this.facturaRepositoryImpl.persist(factura);

            List<Reporte> lista = new ArrayList<>();

            for (int i = 0; i < 10; i++) {
                Reporte reporte = new Reporte();
                reporte.setTitulo("Reporte " + i + 1);
                reporte.setDescripcion("Reporte de prueba " + i + 1);
                reporte.setFactura(factura);
                lista.add(reporte);
            }

            this.reporteService.guardarListaReportes(lista);

            return 0;
        }
    }

}

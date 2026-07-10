package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptor.AuditoriaProducto;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    @AuditoriaProducto
    public void guardarReporte(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo ReporteService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        try {
            Thread.sleep(3000);
        } catch (Exception e) {

        }
        this.reporteRepositoryImpl.persist(reporte);

    }

    @AuditoriaProducto
    public void guardarListaReportes(List<Reporte> lista) {
        for (Reporte repo : lista) {
            this.reporteRepositoryImpl.persist(repo);
        }

    }

    public Reporte buscarPorId(Integer id) {
        return this.reporteRepositoryImpl.findById(id);
    }

    public Reporte buscarPorTitulo(String titulo) {
        return this.reporteRepositoryImpl.buscarPorTitulo(titulo);
    }

}
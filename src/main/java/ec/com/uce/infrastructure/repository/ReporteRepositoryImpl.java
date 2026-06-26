package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Reporte;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteRepositoryImpl implements PanacheRepositoryBase<Reporte, Integer> {

    public Reporte buscarPorTitulo(String titulo) {
        return find("titulo", titulo).firstResult();
    }

}
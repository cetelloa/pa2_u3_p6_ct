package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Estudiante;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class EstudianteRepositoryImpl implements PanacheRepositoryBase<Estudiante, Integer> {

    @Inject
    private EntityManager entityManager;

    public void actualizar(Estudiante estudiante) {
        this.entityManager.merge(estudiante);
    }

}

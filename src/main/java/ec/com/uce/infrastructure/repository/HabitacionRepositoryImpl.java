package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Habitacion;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class HabitacionRepositoryImpl implements PanacheRepository<Habitacion> {

    
}

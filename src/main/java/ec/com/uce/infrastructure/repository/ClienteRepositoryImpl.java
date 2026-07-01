package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Cliente;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ClienteRepositoryImpl implements PanacheRepository<Cliente> {

    
}

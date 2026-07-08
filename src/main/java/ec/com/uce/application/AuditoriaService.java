package ec.com.uce.application;

import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.infrastructure.repository.AuditoriaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class AuditoriaService {

    @Inject
    private AuditoriaRepositoryImpl auditoriaRepositoryImpl;

    @Transactional
    public void insertarAuditoria(Auditoria auditoria) {
        this.auditoriaRepositoryImpl.persist(auditoria);

    }

}

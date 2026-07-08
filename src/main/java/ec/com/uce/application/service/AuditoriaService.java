package ec.com.uce.application.service;

import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.infrastructure.repository.AuditoriaRepositoryImpl;
import jakarta.inject.Inject;

public class AuditoriaService {

    @Inject
    private AuditoriaRepositoryImpl auditoriaRepositoryImpl;

    public void insertarAuditoria(Auditoria auditoria) {
        this.auditoriaRepositoryImpl.persist(auditoria);

    }

}

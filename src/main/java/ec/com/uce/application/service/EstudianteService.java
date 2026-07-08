package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptor.MedirTiempo;
import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.infrastructure.repository.EstudianteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepositoryImpl;

    @MedirTiempo
    public void crearEstudiante(Estudiante estudiante) {
        this.estudianteRepositoryImpl.persist(estudiante);
    }

    @MedirTiempo
    public void actualizarEstudiante(Estudiante estudiante) {
        this.estudianteRepositoryImpl.actualizar(estudiante);
        ;
    }

    @MedirTiempo
    public void eliminarEstudiante(Integer id) {
        this.estudianteRepositoryImpl.deleteById(id);
    }

}

package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptor.Archivo;
import ec.com.uce.application.service.interceptor.Auditar;
import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.infrastructure.repository.EstudianteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepositoryImpl;

    @Auditar
    @Archivo
    public void crearEstudiante(Estudiante estudiante) {
        this.estudianteRepositoryImpl.persist(estudiante);
    }

    @Auditar
    public void actualizarEstudiante(Estudiante estudiante) {
        this.estudianteRepositoryImpl.actualizar(estudiante);

    }

    @Auditar
    public void eliminarEstudiante(Integer id) {
        this.estudianteRepositoryImpl.deleteById(id);
    }

    public Estudiante buscarEstudiante(Integer id) {
        return this.estudianteRepositoryImpl.findById(id);
    }

}

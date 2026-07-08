package ec.com.uce;

import ec.com.uce.application.service.EstudianteService;
import ec.com.uce.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) throws Exception {

            Estudiante estu = new Estudiante();
            estu.setNombre("Carlos Esteban");
            estu.setApellido("Tello Alvarez");
            estu.setCorreo("cetelloa@uce.edu.ec");

            this.estudianteService.crearEstudiante(estu);

            return 0;
        }
    }

}

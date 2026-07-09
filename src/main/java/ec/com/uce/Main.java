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

            // Crear estudiante
            Estudiante estu = new Estudiante();
            estu.setNombre("Esteban");
            estu.setApellido("Alvarez");
            estu.setCorreo("theCarlox@uce.edu.ec");
            this.estudianteService.crearEstudiante(estu);

            // // Eliminar estudiante
            // this.estudianteService.eliminarEstudiante(9);

            // // Actualizar estudiante
            // Estudiante estu2 = this.estudianteService.buscarEstudiante(10);
            // estu2.setNombre("Nuevo_Nombre");
            // this.estudianteService.actualizarEstudiante(estu2);

            return 0;
        }
    }

}

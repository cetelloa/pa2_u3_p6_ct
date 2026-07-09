package ec.com.uce.application.service.interceptor;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

import ec.com.uce.domain.model.Estudiante;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Archivo
@Priority(1)
public class ArchivoInterceptor {

    @AroundInvoke
    public Object archivoInterceptor(InvocationContext context) throws Exception {

        System.out.println("ArchivoInterceptor se creo");

        Object result = context.proceed();

        Estudiante estu = (Estudiante) context.getParameters()[0];

        Integer id = estu.getId();
        String nombreMetodo = context.getMethod().getName();
        LocalDateTime fechaHoraEjecucion = LocalDateTime.now();

        String ruta = "C:\\Users\\fing.labcom\\Documents\\Proyectos_PrograII\\pa2_u3_p6_ct\\registro.txt";

        try (FileWriter fileWriter = new FileWriter("archivo.txt", true)) {
            fileWriter.write("Método: " + nombreMetodo + " | Fecha y hora de ejecución: " + fechaHoraEjecucion
                    + " | Id Estudiante: " + id + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        return result;
    }
}

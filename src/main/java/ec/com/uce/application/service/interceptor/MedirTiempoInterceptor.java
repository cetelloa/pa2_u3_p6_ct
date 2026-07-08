package ec.com.uce.application.service.interceptor;

import java.time.LocalDateTime;
import java.util.Arrays;

import ec.com.uce.application.AuditoriaService;
import ec.com.uce.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@MedirTiempo
@Priority(Interceptor.Priority.APPLICATION)
public class MedirTiempoInterceptor {

    @Inject
    private AuditoriaService auditoriaService;

    @AroundInvoke
    public Object medirTiempoGuardar(InvocationContext context) throws Exception {

        long inicio = System.currentTimeMillis();

        Object result = context.proceed();

        long fin = System.currentTimeMillis();
        long tiempoTotal = fin - inicio;

        String nombreMetodo = context.getMethod().getName();

        String argumentos = Arrays.toString(context.getParameters());

        System.out.println("Método: " + nombreMetodo
                + " | Argumentos: " + argumentos
                + " | Tiempo: " + tiempoTotal + " ms");

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setArgumentos(argumentos);
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucionMs(tiempoTotal);

        auditoriaService.insertarAuditoria(auditoria);

        return result;
    }

}

package ec.com.uce.application.service.interceptor;

import java.time.LocalDateTime;

import ec.com.uce.application.service.AuditoriaService;
import ec.com.uce.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@AuditoriaProducto
@Priority(Interceptor.Priority.APPLICATION)
public class AuditoriaProductoInterceptor {

    @Inject
    private AuditoriaService auditoriaService;

    @AroundInvoke
    public Object medirTiempoGuardar(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();

        Object result = context.proceed();

        long fin = System.currentTimeMillis();

        long tiempoTotal = fin - inicio;

        System.out.println("Tiempo de ejecución: " + (tiempoTotal/1000) + " s");
        String nombreMetodo = context.getMethod().getName();
        LocalDateTime fechaHora = LocalDateTime.now();
        // Insert auditoria en base

        Auditoria audi = new Auditoria();
        audi.setNombreMetodo(nombreMetodo);
        audi.setFechaEjecucion(fechaHora);
        audi.setTiempoEjecucion(tiempoTotal);
        
        this.auditoriaService.guardarAuditoria(audi);
        return result;
    }

}

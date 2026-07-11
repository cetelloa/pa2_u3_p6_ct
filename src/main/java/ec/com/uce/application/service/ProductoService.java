package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptor.AuditoriaProducto;
import ec.com.uce.domain.model.Producto;
import ec.com.uce.infrastructure.repository.ProductoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductoService {

    @Inject
    private ProductoRepositoryImpl productoRepositoryImpl;

    @AuditoriaProducto
    public void guardarListaProductos(List<Producto> lista) {
        for (Producto prod : lista) {
            // try {
            // Thread.sleep(3000);
            // } catch (Exception e) {

            // }
            this.productoRepositoryImpl.persist(prod);
        }

    }

    @AuditoriaProducto
    public void guardarListaProductosParalelo(List<Producto> lista) {
        lista.parallelStream().forEach(produc -> {
            // Logica que se aplica a cada elemento de la lista
            // try {
            // Thread.sleep(3000);
            // } catch (Exception e) {

            // }
            this.productoRepositoryImpl.persist(produc);
        });

    }

}

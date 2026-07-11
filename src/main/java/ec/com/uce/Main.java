package ec.com.uce;

import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ProductoService;
import ec.com.uce.domain.model.Producto;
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
        private ProductoService productoService;

        @Override
        public int run(String... args) throws Exception {

            List<Producto> productos = new ArrayList<>();

            for (int i = 1; i <= 500000; i++) {
                Producto producto = new Producto();
                producto.setNombre("Se me acabaron las ideas ## " + i);
                producto.setPrecio(10.0 * i);
                producto.setDescripcion("Bebida hidratantate  " + i);
                producto.setStock(100 * i);
                productos.add(producto);
            }

            // System.out.println("Guardando productos en paralelo...");
            // System.out.println("#####################################################");
            
            // this.productoService.guardarListaProductos(productos);

            System.out.println("Guardando productos en paralelo...");
            System.out.println("#####################################################");

            this.productoService.guardarListaProductosParalelo(productos);
            return 0;
        }
    }

}

package ec.com.uce.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
@Getter
@Setter
@Entity
@Table(name = "pago")
public class Pago extends PanacheEntityBase {

    @SequenceGenerator(name = "seq_pago_generador", sequenceName = "seq_pago", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_pago_generador")
    @Id
    @Column(name = "pago_id")
    private Integer id;
    @Column(name = "pago_monto")
    private Double monto;
    @Column(name = "pago_fecha")
    private LocalDate fecha;
    @Column(name = "pago_metodo_pago")
    private String metodoPago;
    
   

}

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

@Getter
@Setter
@Entity
@Table(name = "habitacion")
public class Habitacion extends PanacheEntityBase {

    @SequenceGenerator(name = "seq_habitacion_generador", sequenceName = "seq_habitacion", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_habitacion_generador")
    @Id
    @Column(name = "habi_id")
    private Integer id;
    @Column(name = "habi_numero")
    private String numero;
    @Column(name = "habi_tipo")
    private String tipo;
    


}

package ec.com.uce.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "reporte")
public class Reporte extends PanacheEntityBase {

	@SequenceGenerator(name = "seq_reporte_generador", sequenceName = "seq_reporte", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_reporte_generador")

	@Id
	@Column(name = "reporte_id")
	private Integer id;

	@Column(name = "reporte_titulo")
	private String titulo;

	@Column(name = "reporte_descripcion", length = 1000)
	private String descripcion;

	@ManyToOne(optional = false)
	@JoinColumn(name = "fact_id", nullable = false)
	private Factura factura;

}

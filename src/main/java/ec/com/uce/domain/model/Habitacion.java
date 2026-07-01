package ec.com.uce.domain.model;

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

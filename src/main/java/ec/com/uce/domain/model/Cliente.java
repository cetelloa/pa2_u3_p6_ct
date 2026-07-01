package ec.com.uce.domain.model;

@Getter
@Setter
@Entity
@Table(name = "cliente")
public class Cliente extends PanacheEntityBase {

    @SequenceGenerator(name = "seq_cliente_generador", sequenceName = "seq_cliente", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cliente_generador")
    @Id
    @Column(name = "clie_id")
    private Integer id;
    @Column(name = "clie_nombre")
    private String nombre;
    @Column(name = "clie_apellido")
    private String apellido;
    @Column(name = "clie_cedula")
    private String cedula;

}

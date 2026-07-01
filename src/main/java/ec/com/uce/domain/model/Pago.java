package ec.com.uce.domain.model;

@Getter
@Setter
@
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

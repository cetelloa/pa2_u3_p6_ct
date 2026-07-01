package ec.com.uce.domain.model;

@Getter
@Setter
@Entity
@Table(name = "reserva")
public class Reserva extends PanacheEntityBase {

    @SequenceGenerator(name = "seq_reserva_generador", sequenceName = "seq_reserva", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_reserva_generador")
    @Id
    @Column(name = "rese_id")
    private Integer id;
    @Colum(name = "rese_codigo")
    private String codigo;
    @Column(name = "rese_fecha_reserva")
    private LocalDate fechaReserva;
    @Column(name = "estado")
    private String estado;

}

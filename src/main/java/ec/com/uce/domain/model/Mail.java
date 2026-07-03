package ec.com.uce.domain.model;

import java.time.LocalDate;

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
@Table(name = "mail")
public class Mail extends PanacheEntityBase {

    @SequenceGenerator(name = "seq_mail_generador", sequenceName = "seq_mail", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_mail_generador")

    @Id
    @Column(name = "mail_id")
    private Integer id;

    @Column(name = "mail_remitente")
    private String remitente;

    @Column(name = "mail_destinatario")
    private String destinatario;

    @Column(name = "mail_asunto")
    private String asunto;

    @Column(name = "mail_mensaje", length = 1000)
    private String mensaje;

    @Column(name = "mail_fecha_envio")
    private LocalDate fechaEnvio;

    @Column(name = "mail_leido")
    private Boolean leido;

    @ManyToOne
    @JoinColumn(name = "fact_id")
    private Factura factura;

}

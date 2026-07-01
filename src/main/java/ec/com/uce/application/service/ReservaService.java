package ec.com.uce.application.service;

import java.time.LocalDate;

import ec.com.uce.application.service.interceptor.TiempoGuardar;
import ec.com.uce.domain.model.Cliente;
import ec.com.uce.domain.model.Habitacion;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Pago;
import ec.com.uce.domain.model.Reserva;
import ec.com.uce.infrastructure.repository.ReservaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ReservaService {

    @Inject
    private ReservaRepositoryImpl reservaRepositoryImpl;

    @Inject
    private ClienteService clienteService;

    @Inject
    private HabitacionService habitacionService;

    @Inject
    private PagoService pagoService;

    @Inject
    private MailService mailService;

    @TiempoGuardar
    public void crearReserva(Reserva reserva) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.reservaRepositoryImpl.persist(reserva);

        Cliente cliente = new Cliente();
        cliente.setNombre("Carlos");
        cliente.setApellido("Tello");
        cliente.setCedula("1755665609");
        this.clienteService.crearCliente(cliente);

        Habitacion habitacion = new Habitacion();
        habitacion.setNumero("25");
        habitacion.setTipo("Sencilla");
        this.habitacionService.crearHabitacion(habitacion);

        Mail mail = new Mail();
        mail.setAsunto("Reserva Generada");
        mail.setDestinatario("cetelloa@uce.edu.ec");
        mail.setFechaEnvio(LocalDate.now());
        this.mailService.guardarMail(mail);

        Pago pago = new Pago();
        pago.setFecha(LocalDate.now());
        pago.setMonto(250.24);
        pago.setMetodoPago("Efectivo");
        this.pagoService.crearPago(pago);



    }

}

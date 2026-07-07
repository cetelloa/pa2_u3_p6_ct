package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import lombok.Setter;
@Dependent
@Setter
public class MailServiceTarea implements Runnable {

    @Inject
    private MailService mailService;

    private Mail mail;


    @Override
    public void run() {
        System.out.println("Nombre del hilo MailServiceTarea: " + Thread.currentThread().getName());
        this.mailService.guardarMail(mail);
        System.out.println("Termino el hilo ");
    }

}

package ms.com.uce.application.service;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import ms.com.uce.domain.model.Mail;
@Dependent
public class MailServiceTarea implements Runnable {

    @Inject
    private MailService mailService;

    private Mail mail;

    @Override
    public void run() {
        this.mailService.guardarMail(this.mail);
    }
    public void setMail(Mail mail) {
        this.mail = mail;
    }

}

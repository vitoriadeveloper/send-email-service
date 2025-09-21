package com.vitoriadeveloper.emailservice.infra.ses;

import com.vitoriadeveloper.emailservice.adapters.EmailSenderGateway;
import com.vitoriadeveloper.emailservice.core.exceptions.EmailServiceException;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.ses.SesClient;
import software.amazon.awssdk.services.ses.model.*;

@Service
public class SesEmailSender implements EmailSenderGateway {
    private final SesClient sesClient;

    public SesEmailSender(SesClient sesClient) {
        this.sesClient = sesClient;
    }

    @Override
    public void sendEmail(String to, String subject, String body) {
        try {
            Destination destination = Destination.builder()
                    .toAddresses(to)
                    .build();
            Message message = Message.builder()
                    .subject(Content.builder().data(subject).build())
                    .body(Body.builder()
                            .text(Content.builder().data(body).build())
                            .build())
                    .build();

            SendEmailRequest request = SendEmailRequest.builder()
                    .source("vitoriacarolinadantas@gmail.com")
                    .destination(destination)
                    .message(message)
                    .build();

            sesClient.sendEmail(request);
            System.out.println("✅Email enviado com sucesso ✅🚀");
        } catch (SesException e) {
            System.err.println("❌ Erro ao enviar e-mail: " + e.awsErrorDetails().errorMessage());
            throw new EmailServiceException(e.getMessage(), e.getCause());
        }
    }
}

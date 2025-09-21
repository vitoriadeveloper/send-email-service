package com.vitoriadeveloper.emailservice.adapters;

// representa contrato da plicacao com o servico a ser utilizado
public interface EmailSenderGateway {
    void sendEmail(String to, String subject, String body);
}

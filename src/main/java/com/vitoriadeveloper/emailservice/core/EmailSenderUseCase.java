package com.vitoriadeveloper.emailservice.core;

// representa o contrato da aplicacao, as regras de negocio
public interface EmailSenderUseCase {
    void sendEmail(String to, String subject, String body);
}

package com.alertas.ms_alertas.consumer;

import com.alertas.ms_alertas.config.RabbitConfig;
import com.alertas.ms_alertas.dto.AlertaMessage;
import com.alertas.ms_alertas.model.Alertas;
import com.alertas.ms_alertas.repository.AlertasRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AlertaConsumer {

    private final AlertasRepository repository;

    public AlertaConsumer(AlertasRepository repository) {
        this.repository = repository;
    }

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void recibirAlerta(AlertaMessage mensaje) {

        System.out.println("Evento recibido: " + mensaje.getMensaje());

        Alertas alerta = new Alertas();
        alerta.setPacienteId(mensaje.getPacienteId());
        alerta.setMensaje(mensaje.getMensaje());
        alerta.setEstado("RECIBIDA");

        repository.save(alerta);

        System.out.println(
                "Alerta almacenada para paciente "
                        + mensaje.getPacienteId());
    }
}
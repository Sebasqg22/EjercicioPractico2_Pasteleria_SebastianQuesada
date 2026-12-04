package com.Caso2.pasteleria.service.impl;
import com.Caso2.pasteleria.service.CorreoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class CorreoServiceImpl implements CorreoService {
    @Autowired
    private JavaMailSender mailSender;
    @Value("${spring.mail.username}")
    private String remitente;
    @Override
    public void enviarActivacion(String correo, String nombre, String token) {
        String enlace = "http://localhost:8087/registro/activar?token=" + token;

        SimpleMailMessage mensaje = new SimpleMailMessage();

        mensaje.setFrom(remitente);
        mensaje.setTo(correo);
        mensaje.setSubject("Activa tu cuenta - Dulce Antojo");

        mensaje.setText("Hola " + nombre + ",\n\n"
                + "Gracias por registrarte en nuestra pasteleria.\n"
                + "Para activar tu cuenta ingresa al siguiente enlace:\n\n"
                + enlace + "\n\n"
                + "Saludos, Pasteleria Dulce Antojo.");

        mailSender.send(mensaje);
    }
}
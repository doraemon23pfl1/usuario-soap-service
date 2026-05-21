package com.example.usuario_soap_service.service;

import com.example.usuario_soap_service.model.UsuarioRequest;
import com.example.usuario_soap_service.model.UsuarioResponse;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    public UsuarioResponse registrarUsuario(UsuarioRequest request) {
        UsuarioResponse response = new UsuarioResponse();

        if (request.getNombre() == null || request.getCorreo() == null) {
            response.setMensaje("Error: nombre y correo son obligatorios.");
        } else {
            response.setMensaje("Usuario " + request.getNombre() +
                    " registrado correctamente con correo " +
                    request.getCorreo() +
                    " y edad " + request.getEdad());
        }

        return response;
    }
}

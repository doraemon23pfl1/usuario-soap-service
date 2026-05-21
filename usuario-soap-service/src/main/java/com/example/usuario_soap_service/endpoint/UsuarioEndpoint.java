package com.example.usuario_soap_service.endpoint;

import com.example.usuario_soap_service.model.UsuarioRequest;
import com.example.usuario_soap_service.model.UsuarioResponse;
import com.example.usuario_soap_service.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class UsuarioEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/usuario";

    @Autowired
    private UsuarioService usuarioService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "UsuarioRequest")
    @ResponsePayload
    public UsuarioResponse registrarUsuario(@RequestPayload UsuarioRequest request) {
        return usuarioService.registrarUsuario(request);
    }
}

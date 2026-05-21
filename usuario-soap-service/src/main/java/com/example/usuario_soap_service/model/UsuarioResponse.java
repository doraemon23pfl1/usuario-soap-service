package com.example.usuario_soap_service.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement; // <-- IMPORTANTE
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
        "mensaje"
})
@XmlRootElement(name = "UsuarioResponse", namespace = "http://example.com/usuario")
public class UsuarioResponse {

    @XmlElement(namespace = "http://example.com/usuario") // <-- Vincular al namespace
    private String mensaje;

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
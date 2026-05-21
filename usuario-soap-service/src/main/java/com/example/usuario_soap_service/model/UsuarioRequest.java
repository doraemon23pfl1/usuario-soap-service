package com.example.usuario_soap_service.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement; // <-- IMPORTANTE
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
        "nombre",
        "edad",
        "correo"
})
@XmlRootElement(name = "UsuarioRequest", namespace = "http://example.com/usuario")
public class UsuarioRequest {

    @XmlElement(namespace = "http://example.com/usuario") // <-- Vincular al namespace
    private String nombre;

    @XmlElement(namespace = "http://example.com/usuario") // <-- Vincular al namespace
    private int edad;

    @XmlElement(namespace = "http://example.com/usuario") // <-- Vincular al namespace
    private String correo;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
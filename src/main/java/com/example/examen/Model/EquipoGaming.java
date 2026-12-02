package com.example.examen.Model;

import java.rmi.server.UID;

public abstract class EquipoGaming {
    private int uid;
    private String marca;
    private String modelo;
    private int anioAdquisicion;
    private int horasUso;
    private String tipo;
    private String rut;
    private int precio;

    private Cliente cliente;
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }


    public EquipoGaming(String marca, String modelo, int anioAdquisicion, int horasUso, String tipo) {
        this.marca = marca;
        this.modelo = modelo;
        this.anioAdquisicion = anioAdquisicion;
        this.horasUso = horasUso;
        this.tipo = tipo;
    }

    public int getUid() {return uid;}
    public String getMarca() {return marca;}
    public String getModelo() {return modelo;}
    public int getAnioAdquisicion() {return anioAdquisicion;}
    public int getHorasUso() {return horasUso;}
    public String getTipo() {return tipo;}


    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setUid(int uid) {this.uid = uid;}

    public void setRut(String rut) {this.rut = rut;}
    public String getRut() {return rut;}

    public int precioTotal(){return 0;};
}

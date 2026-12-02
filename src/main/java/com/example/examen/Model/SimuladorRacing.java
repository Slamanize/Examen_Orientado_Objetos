package com.example.examen.Model;

public class SimuladorRacing extends EquipoGaming {
    private boolean tipoVolante;
    private int cantidadPedales;
    private int precio = 4500;

    public SimuladorRacing( String marca, String modelo, int anioAdquisicion, int horasUso, String tipo, boolean tipoVolante, int cantidadPedales) {
        super( marca, modelo, anioAdquisicion, horasUso, tipo);
        this.tipoVolante = tipoVolante;
        this.cantidadPedales = cantidadPedales;
        setTipo("SimuladorRacing");
    }

    public boolean isTipoVolante() {return tipoVolante;}
    public int getCantidadPedales() {return cantidadPedales;}


    public int precioTotal(){
        if(!tipoVolante){
            return precio*getHorasUso()+2000;
        }
        return precio*getHorasUso();
    }

    public String getTipo() {
        return super.getTipo();
    }
}

package com.example.examen.Model;

public class Consola extends EquipoGaming {
    private int generacion;
    private int almacenamiento;
    private int precio = 2500;

    public Consola(String marca, String modelo, int anioAdquisicion, int horasUso, String tipo, int generacion, int almacenamiento) {
        super( marca, modelo, anioAdquisicion, horasUso, tipo);
        this.generacion = generacion;
        this.almacenamiento = almacenamiento;
        setTipo("Consola");
    }

    public int getGeneracion() {return generacion;}
    public int getAlmacenamiento() {return almacenamiento;}

    public int precioTotal(){
        if(almacenamiento >= 1000){
            int preT = precio * getHorasUso();
            return preT + 1000;
        }
        return precio*getHorasUso();
    }
    @Override
    public String getTipo() {
        return super.getTipo();
    }

}

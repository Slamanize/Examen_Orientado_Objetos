package com.example.examen.Model;

public class PCGamer extends EquipoGaming{
    private int memoriaRam;
    private boolean tieneGPU;
    private int precio = 3000;

    public PCGamer( String marca, String modelo, int anioAdquisicion, int horasUso, String tipo, int memoriaRam, boolean tieneGPU) {
        super(marca, modelo, anioAdquisicion, horasUso, tipo);
        this.memoriaRam = memoriaRam;
        this.tieneGPU = tieneGPU;
        setTipo("PcGamer");
    }

    public int getMemoriaRam() {return memoriaRam;}
    public boolean isTieneGPU() {return tieneGPU;}

    public int precioTotal(){
        if(memoriaRam/16>1){
            int mult = memoriaRam/16 - 1;
            return precio*getHorasUso() + 500 * mult;
        }
        return precio * getHorasUso();
    }

    @Override
    public String getTipo() {
        return super.getTipo();
    }
}

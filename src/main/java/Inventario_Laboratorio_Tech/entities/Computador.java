package Inventario_Laboratorio_Tech.entities;

public class Computador extends Equipamento{
    private String processador;
    private int quantMemoria;

    public Computador() {

    }

    public Computador(int id, String marca, String processador, int quantMemoria) {
        super(id, marca);
        this.processador = processador;
        this.quantMemoria = quantMemoria;
    }

    public int getQuantMemoria() {
        return quantMemoria;
    }

    public void setQuantMemoria(int quantMemoria) {
        this.quantMemoria = quantMemoria;
    }

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }
    @Override
    public String toString() {
        return super.toString()+ ","+this.processador+ "," +this.quantMemoria+"GB";
    }
}

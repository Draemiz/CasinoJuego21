package com.krakedev.juegos.entidades;

public class Carta {
	private String valor;
    private int valorJuego;
    private String palo;
    
    public Carta(String valor, String palo) {
        this.valor = valor;
        this.palo = palo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public int getValorJuego() {
        return valorJuego;
    }

    public void setValorJuego(int valorJuego) {
        this.valorJuego = valorJuego;
    }

    public String getPalo() {
        return palo;
    }

    public void setPalo(String palo) {
        this.palo = palo;
    }

    // NUEVO METODO CLAVE 🔥
    public void calcularValorJuego() {
        switch (valor) {
            case "A":
                valorJuego = 11;
                break;
            case "J":
            case "Q":
            case "K":
                valorJuego = 10;
                break;
            default:
                valorJuego = Integer.parseInt(valor);
        }
    }

    
    public void imprimir() {
        String mensaje = "Valor: " + valor
                + "\nValor juego: " + valorJuego
                + "\nPalo: " + palo;

        System.out.println(mensaje);
    }
}

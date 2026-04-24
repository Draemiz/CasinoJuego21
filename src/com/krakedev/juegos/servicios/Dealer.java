package com.krakedev.juegos.servicios;
import java.util.ArrayList;
import com.krakedev.juegos.entidades.Carta;

public class Dealer {
	
	private ArrayList<Carta> naipe;
	
	public Dealer() {
        naipe = new ArrayList<>();
        generarNaipe();
    }
	
	public ArrayList<Carta> getNaipe() {
	    return naipe;
	}
	// genero las 52 cartas
    public void generarNaipe() {

        ArrayList<String> palos = new ArrayList<>();
        palos.add("T");
        palos.add("CN");
        palos.add("CR");
        palos.add("D");

        for (String palo : palos) {

            naipe.add(new Carta("A", palo));

            for (int i = 2; i <= 10; i++) {
                naipe.add(new Carta(String.valueOf(i), palo));
            }

            naipe.add(new Carta("J", palo));
            naipe.add(new Carta("Q", palo));
            naipe.add(new Carta("K", palo)); 
        }
    }
	
    //imprimo naipe
    
    public void imprimirNaipe() {
        for (Carta carta : naipe) {
            carta.imprimir();
        }
    }
    
    //valido cuantas cartas tengo
    
    public int contarCartas() {
        return naipe.size();
    }
	
    //generar aleatorio
    
    public int generarAleatorio(int maximo) {
        int numero = (int)(Math.random() * (maximo + 1));
        return numero;
    }
    
    //agrego carta
    
    public Carta entregarCarta() {

        int posicion = generarAleatorio(naipe.size() - 1);

        Carta carta = naipe.get(posicion);

        naipe.remove(posicion);

        return carta;
    }
    
    
    
}

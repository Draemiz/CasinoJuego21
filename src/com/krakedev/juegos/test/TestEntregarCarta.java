package com.krakedev.juegos.test;

import com.krakedev.juegos.servicios.Dealer;
import com.krakedev.juegos.entidades.Carta;

public class TestEntregarCarta {

    public static void main(String[] args) {

        Dealer d = new Dealer();

        for (int i = 0; i < 5; i++) {
            Carta c = d.entregarCarta();
            c.imprimir();
            System.out.println("Cartas restantes: " + d.contarCartas());
        }
    }
}
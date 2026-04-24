package com.krakedev.juegos.test;

import com.krakedev.juegos.servicios.Dealer;

public class TestConstructorDealer {

    public static void main(String[] args) {

        Dealer dealer = new Dealer();

        
        System.out.println("Total cartas: " + dealer.contarCartas());
        dealer.imprimirNaipe();
    }
}
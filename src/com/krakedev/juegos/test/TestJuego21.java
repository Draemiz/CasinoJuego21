package com.krakedev.juegos.test;

import com.krakedev.juegos.servicios.Juego21;
import com.krakedev.juegos.entidades.Jugador;

public class TestJuego21 {

    public static void main(String[] args) {

        Juego21 juego = new Juego21();

        //inicializar juego
        juego.inicializar();

        // crear 3 jugadores
        Jugador j1 = new Jugador();
        j1.setNickname("Alex");

        Jugador j2 = new Jugador();
        j2.setNickname("Maria");

        Jugador j3 = new Jugador();
        j3.setNickname("Luis");

        //agregarlos
        juego.agregarJugador(j1);
        juego.agregarJugador(j2);
        juego.agregarJugador(j3);

        //repartir una ronda
        juego.repartirRonda();

        //imprimir jugadores
        j1.imprimir();
        j2.imprimir();
        j3.imprimir();

        //verificar naipe restante
        System.out.println("=== Naipe restante ===");
        juego.getDealer().imprimirNaipe();
        
        Juego21 juego = new Juego21();
        juego.inicializar();

        Jugador j1 = new Jugador();
        j1.setNickname("Alex");

        Jugador j2 = new Jugador();
        j2.setNickname("Maria");

        Jugador j3 = new Jugador();
        j3.setNickname("Luis");

        juego.agregarJugador(j1);
        juego.agregarJugador(j2);
        juego.agregarJugador(j3);

        // 🔥 PRUEBA 1
        ArrayList<Jugador> ganadores = juego.jugar();

        System.out.println("=== RESULTADO ===");

        if (ganadores.isEmpty()) {
            System.out.println("No hubo ganador");
        } else {
            for (Jugador j : ganadores) {
                System.out.println("Ganador: " + j.getNickname());
            }
        }

        // 🔥 PRUEBA 2 (varias veces)
        for (int i = 0; i < 10; i++) {

            j1.limpiarCartas();
            j2.limpiarCartas();
            j3.limpiarCartas();

            juego.inicializar();

            ganadores = juego.jugar();

            if (!ganadores.isEmpty()) {
                System.out.println("Ganador encontrado en intento " + i);
                break;
            }
        }
    }
}
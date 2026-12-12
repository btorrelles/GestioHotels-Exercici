
package gestiohotels_exerciciavaluable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/**
 * EXERCICI: Gestió de Reserves d'Hotel (Mòdul de Programació — DAM)
 *
 * Esquelet inicial. Implementa TOTA la lògica dins d'aquesta classe
 * (o en altres classes del mateix paquet, sempre que aquesta sigui la
 * classe principal amb el mètode main).
 *
 * IMPORTANT: no canvies el nom del paquet, el nom del fitxer ni el nom
 * de la classe: les proves automàtiques ho requereixen.
 */

public class GestioReservesHotel {

    // TODO: constants del sistema
    //  - Capacitat inicial: Estàndard = 30, Suite = 20, Deluxe = 10
    //  - IVA = 21 (%)

    // TODO: estructures de dades (HashMap, ArrayList...) per a
    //  - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€
    //  - Preus serveis: Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€
    //  - Disponibilitat per tipus d'habitació
    //  - Reserves (clau = codi de reserva de 3 dígits)
    // Constants

    private static final int IVA = 21;

    private static final int CAPACITAT_ESTANDARD = 30;
    private static final int CAPACITAT_SUITE = 20;
    private static final int CAPACITAT_DELUXE = 10;

    // Estructures de dades
    private static HashMap<String, Integer> preusHabitacions = new HashMap<>();
    private static HashMap<String, Integer> preusServeis = new HashMap<>();
    private static HashMap<String, Integer> disponibilitat = new HashMap<>();
    private static HashMap<String, Reserva> reserves = new HashMap<>();

    private static Scanner teclat;

    // Inicialitzar preus i disponibilitat
    public static void inicialitzarPreus() {

        preusHabitacions.put("Estàndard", 50);
        preusHabitacions.put("Suite", 100);
        preusHabitacions.put("Deluxe", 150);

        preusServeis.put("Esmorzar", 10);
        preusServeis.put("Gimnàs", 15);
        preusServeis.put("Spa", 20);
        preusServeis.put("Piscina", 25);

        disponibilitat.put("Estàndard", CAPACITAT_ESTANDARD);
        disponibilitat.put("Suite", CAPACITAT_SUITE);
        disponibilitat.put("Deluxe", CAPACITAT_DELUXE);
    }

    // Programa principal
    public static void main(String[] args) {

         // TODO: bucle amb el menú de 6 opcions fins que l'usuari triï 6 (Sortir)   
        inicialitzarPreus();
    // TODO: implementa, com a mínim, aquestes funcions:
    //  inicialitzarPreus(), mostrarMenu(), gestionarOpcio(int),
    //  reservarHabitacio(), alliberarHabitacio(), consultarDisponibilitat(),
    //  obtindreReserva(), obtindreReservaPerTipus(), calcularPreuTotal(),
    //  generarCodiReserva()
        teclat = new Scanner(System.in);

        int opcio = 0;

        while (opcio != 6) {

            mostrarMenu();

            System.out.print("Selecciona una opció: ");
            opcio = teclat.nextInt();

            gestionarOpcio(opcio);
        }

        System.out.println("Gràcies per utilitzar la gestió de reserves!");

        teclat.close();
    }

    // Mostrar menú
    public static void mostrarMenu() {

        System.out.println("\n===== Gestió de Reserves d'Hotel =====");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
    }

    // Gestionar opcions
    public static void gestionarOpcio(int opcio) {

        switch (opcio) {

            case 1:
                reservarHabitacio();
                break;

            case 2:
                alliberarHabitacio();
                break;

            case 3:
                consultarDisponibilitat();
                break;

            case 4:
                consultarReserva();
                break;

            case 5:
                consultarReservesPerTipus();
                break;
            
                
            

            case 6:
                System.out.println("Eixint del programa...");
                break;

            default:
                System.out.println("Opció no vàlida.");
        }
    }

    // Generar un codi de reserva de tres xifres
    public static String generarCodiReserva() {

        int codi;

        do {
            codi = (int) (Math.random() * 900) + 100;
        } while (reserves.containsKey(String.valueOf(codi)));

        return String.valueOf(codi);
    }

    // Calcular el preu total amb IVA
    public static double calcularPreuTotal(String tipusHabitacio,
                                           ArrayList<String> serveis) {

        double preu = preusHabitacions.get(tipusHabitacio);

        for (String servei : serveis) {
            preu += preusServeis.get(servei);
        }

        preu = preu * (1 + IVA / 100.0);

        return Math.round(preu * 100.0) / 100.0;
    }

    // Reservar una habitació
    public static void reservarHabitacio() {

        System.out.println("\nTipus d'habitació:");
        System.out.println("1. Estàndard - 50 €");
        System.out.println("2. Suite - 100 €");
        System.out.println("3. Deluxe - 150 €");
        System.out.println("0. Tornar");

        System.out.print("Selecciona el tipus: ");
        int tipus = teclat.nextInt();

        String habitacio;

        switch (tipus) {
            case 1:
                habitacio = "Estàndard";
                break;
            case 2:
                habitacio = "Suite";
                break;
            case 3:
                habitacio = "Deluxe";
                break;
            case 0:
                return;
            default:
                System.out.println("Opció no vàlida.");
                return;
        }

        if (disponibilitat.get(habitacio) <= 0) {
            System.out.println("No queden habitacions disponibles.");
            return;
        }

        ArrayList<String> serveis = new ArrayList<>();

        int servei;

        do {

            System.out.println("\nServeis addicionals:");
            System.out.println("1. Esmorzar - 10 €");
            System.out.println("2. Gimnàs - 15 €");
            System.out.println("3. Spa - 20 €");
            System.out.println("4. Piscina - 25 €");
            System.out.println("0. Acabar");

            System.out.print("Selecciona un servei: ");
            servei = teclat.nextInt();

            String nomServei = null;

            switch (servei) {
                case 1:
                    nomServei = "Esmorzar";
                    break;
                case 2:
                    nomServei = "Gimnàs";
                    break;
                case 3:
                    nomServei = "Spa";
                    break;
                case 4:
                    nomServei = "Piscina";
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Servei no vàlid.");
            }

            if (nomServei != null) {

                if (!serveis.contains(nomServei)) {
                    serveis.add(nomServei);
                } else {
                    System.out.println("Aquest servei ja està afegit.");
                }
            }

        } while (servei != 0);

        double preuTotal = calcularPreuTotal(habitacio, serveis);

        String codi = generarCodiReserva();

        Reserva reserva = new Reserva(
            codi, habitacio, serveis, preuTotal
        );

        reserves.put(codi, reserva);

        disponibilitat.put(
            habitacio,
            disponibilitat.get(habitacio) - 1
        );

        System.out.println("\nReserva creada!");
        System.out.println("Codi de reserva: " + codi);
        System.out.printf("Preu total: %.2f €%n", preuTotal);
    }

    // Alliberar una habitació
    public static void alliberarHabitacio() {

        System.out.print("Introdueix el codi de reserva: ");
        String codi = teclat.next();

        Reserva reserva = reserves.get(codi);

        if (reserva != null) {

            String habitacio = reserva.getTipusHabitacio();

            reserves.remove(codi);

            disponibilitat.put(
                habitacio,
                disponibilitat.get(habitacio) + 1
            );

            System.out.println("Reserva alliberada correctament.");

        } else {

            System.out.println("Codi de reserva no trobat.");
        }
    }

    // Consultar disponibilitat
    public static void consultarDisponibilitat() {

        System.out.println("\n===== Disponibilitat =====");

        for (String habitacio : disponibilitat.keySet()) {

            int lliures = disponibilitat.get(habitacio);
            int ocupades = 0;

            for (Reserva reserva : reserves.values()) {

                if (reserva.getTipusHabitacio().equals(habitacio)) {
                    ocupades++;
                }
            }

            System.out.println("\n" + habitacio);
            System.out.println("Habitacions lliures: " + lliures);
            System.out.println("Habitacions ocupades: " + ocupades);
        }
    }

    // Consultar les dades d'una reserva
    public static void consultarReserva() {

        System.out.print("Introdueix el codi de reserva: ");
        String codi = teclat.next();

        Reserva reserva = reserves.get(codi);

        if (reserva != null) {

            System.out.println("\n===== Dades de la reserva =====");
            System.out.println("Codi: " + reserva.getCodi());
            System.out.println("Habitació: " + reserva.getTipusHabitacio());
            System.out.println("Serveis: " + reserva.getServeis());
            System.out.printf("Preu total: %.2f €%n",
                              reserva.getPreuTotal());

        } else {

            System.out.println("Codi de reserva no trobat.");
        }
    }

    // Consultar reserves per tipus d'habitació
    public static void consultarReservesPerTipus() {

        System.out.println("\n===== Reserves per tipus =====");

        System.out.println("\nHabitacions Estàndard:");
        mostrarReservesPerTipus("Estàndard");

        System.out.println("\nHabitacions Suite:");
        mostrarReservesPerTipus("Suite");

        System.out.println("\nHabitacions Deluxe:");
        mostrarReservesPerTipus("Deluxe");
    }

    // Mostrar les reserves d'un tipus concret
    public static void mostrarReservesPerTipus(String tipus) {

        boolean trobada = false;

        for (Reserva reserva : reserves.values()) {

            if (reserva.getTipusHabitacio().equals(tipus)) {

                System.out.println(
                    "Codi: " + reserva.getCodi()
                    + " | Serveis: " + reserva.getServeis()
                    + " | Preu: " + reserva.getPreuTotal() + " €"
                );

                trobada = true;
            }
        }

        if (!trobada) {
            System.out.println("No hi ha reserves d'aquest tipus.");
        }
    }
}

// Classe Reserva
class Reserva {

    private String codi;
    private String tipusHabitacio;
    private ArrayList<String> serveis;
    private double preuTotal;

    public Reserva(String codi, String tipusHabitacio,
                   ArrayList<String> serveis, double preuTotal) {

        this.codi = codi;
        this.tipusHabitacio = tipusHabitacio;
        this.serveis = serveis;
        this.preuTotal = preuTotal;
    }

    public String getCodi() {
        return codi;
    }

    public String getTipusHabitacio() {
        return tipusHabitacio;
    }

    public ArrayList<String> getServeis() {
        return serveis;
    }

    public double getPreuTotal() {
        return preuTotal;
    }
}


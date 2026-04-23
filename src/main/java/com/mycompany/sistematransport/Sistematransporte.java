package com.mycompany.sistematransport;

public class Sistematransporte {
    public static void main(String[] args) {

        Camion camion = new Camion(101, 10);

        camion.precioTehuantepec = 50;
        camion.precioSalinaCruz = 80;

        camion.abordar("Ana", "Tehuantepec");
        camion.abordar("Luis", "Tehuantepec");
        camion.abordar("Carlos", "Tehuantepec");
        camion.abordar("Marta", "Tehuantepec");
        camion.abordar("Pedro", "Tehuantepec");

        camion.abordar("Sofia", "Salina Cruz");
        camion.abordar("Juan", "Salina Cruz");
        camion.abordar("Elena", "Salina Cruz");
        camion.abordar("Diego", "Salina Cruz");
        camion.abordar("Laura", "Salina Cruz");

        camion.mostrarResumen();

        System.out.println("Total recaudado: $" + camion.calcularIngresos());
    }
}
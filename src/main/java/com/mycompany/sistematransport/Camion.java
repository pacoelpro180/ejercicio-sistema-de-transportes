package com.mycompany.sistematransport;

public class Camion {

    int numeroUnidad;
    int capacidad;
    int totalPasajeros;
    double ingresosTotales;
    int contadorFolio;

    int pasajerosTehuantepec;
    int pasajerosSalinaCruz;

    double precioTehuantepec;
    double precioSalinaCruz;

    public Camion(int numeroUnidad, int capacidad) {
        this.numeroUnidad = numeroUnidad;
        this.capacidad = capacidad;
        this.totalPasajeros = 0;
        this.ingresosTotales = 0;
        this.contadorFolio = 0;
        this.pasajerosTehuantepec = 0;
        this.pasajerosSalinaCruz = 0;
    }

    public void abordar(Pasajero p) {

        if (totalPasajeros >= capacidad) {
            System.out.println("Camión lleno. No se puede abordar a " + p.nombre);
            return;
        }

        contadorFolio++;
        p.folio = contadorFolio;

        double precio = 0;

        if (p.destino.equalsIgnoreCase("Tehuantepec")) {
            precio = precioTehuantepec;
            pasajerosTehuantepec++;
        } else if (p.destino.equalsIgnoreCase("Salina Cruz")) {
            precio = precioSalinaCruz;
            pasajerosSalinaCruz++;
        } else {
            System.out.println("Destino inválido para " + p.nombre);
            return;
        }

        if (precio < 10) {
            precio = 10;
        }

        ingresosTotales += precio;
        totalPasajeros++;

        System.out.println("Pasajero: " + p.nombre +
                " | Destino: " + p.destino +
                " | Folio: " + p.folio +
                " | Pago: $" + precio);
    }

    public void abordar(String nombre, String destino) {
        Pasajero p = new Pasajero(nombre, destino);
        abordar(p);
    }

    public double calcularIngresos() {
        return ingresosTotales;
    }

    public void mostrarResumen() {
        System.out.println("\n--- RESUMEN DEL VIAJE ---");
        System.out.println("Unidad: " + numeroUnidad);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Total pasajeros: " + totalPasajeros);
        System.out.println("Pasajeros a Tehuantepec: " + pasajerosTehuantepec);
        System.out.println("Pasajeros a Salina Cruz: " + pasajerosSalinaCruz);
        System.out.println("Ingresos totales: $" + ingresosTotales);
    }
}
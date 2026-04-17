package com.concesionario.premium;

/**
 * Gestiona la información técnica y de precios de los vehículos en stock.
 * @author Ibrahim
 * @version 1.0
 * @since 2026-04-17
 */
public class Vehiculo {
    private String bastidor;
    private int caballos;

    /**
     * Crea una instancia de un vehículo con sus datos de fábrica.
     * @param bastidor Código alfanumérico único del chasis.
     * @param caballos Potencia neta del motor en CV.
     */
    public Vehiculo(String bastidor, int caballos) {
        this.bastidor = bastidor;
        this.caballos = caballos;
    }

    /**
     * Determina si el coche es apto para zonas de bajas emisiones.
     * @param etiqueta Tipo de distintivo ambiental (0, ECO, C, B).
     * @return true si el vehículo puede circular sin restricciones.
     */
    public boolean esEcologico(String etiqueta) {
        return etiqueta.equals("0") || etiqueta.equals("ECO");
    }

    /**
     * @deprecated Método sustituido por el nuevo sistema de gestión de potencia.
     * @since 1.0
     */
    @Deprecated
    public void resetearContador() {
        this.caballos = 0;
    }
}

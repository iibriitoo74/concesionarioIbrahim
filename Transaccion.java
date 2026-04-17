package com.concesionario.premium;

/**
 * Controla el flujo de caja y la formalización de contratos de compraventa.
 * @author Ibrahim
 * @version 1.0
 * @since 2026-04-17
 */
public class Transaccion {
    private double importeTotal;
    private String metodoPago;

    /**
     * Registra una nueva operación financiera en el sistema.
     * @param importe Cantidad total de la operación en euros.
     * @param metodo Forma de pago (Efectivo, Transferencia, Financiación).
     */
    public Transaccion(double importe, String metodo) {
        this.importeTotal = importe;
        this.metodoPago = metodo;
    }

    /**
     * Aplica un recargo financiero basado en el método de pago seleccionado.
     * @param porcentaje Tasa de interés a aplicar sobre el total.
     * @return El importe final tras sumar los costes de gestión.
     * @throws Exception Si el porcentaje de recargo es negativo o incoherente.
     */
    public double aplicarRecargo(double porcentaje) throws Exception {
        if (porcentaje < 0) {
            throw new Exception("El recargo no puede ser negativo");
        }
        this.importeTotal += (this.importeTotal * (porcentaje / 100));
        return this.importeTotal;
    }

    /**
     * Genera un identificador de contrato aleatorio para la transacción.
     * @return Una cadena de texto con el ID del contrato firmado.
     */
    public String obtenerIDContrato() {
        return "CON-" + Math.random() * 1000;
    }
}

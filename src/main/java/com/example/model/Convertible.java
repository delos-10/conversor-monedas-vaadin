package com.example.model;

/**
 * Interfaz que define el contrato básico (capacidad) para cualquier moneda
 * capaz de convertirse usando el dólar (USD) como referencia común y formatearse.
 */
public interface Convertible {

    /**
     * Convierte una cantidad de esta moneda a dólares estadounidenses (USD).
     *
     * @param cantidad monto en la moneda actual.
     * @return equivalente exacto en USD.
     */
    double convertirADolares(double cantidad);

    /**
     * Convierte una cantidad en dólares (USD) a esta moneda.
     *
     * @param dolares monto en USD.
     * @return equivalente exacto en esta moneda.
     */
    double convertirDesdeDolares(double dolares);

    /**
     * Formatea un valor numérico con símbolo y código ISO de la moneda.
     *
     * @param cantidad valor a formatear.
     * @return texto legible del monto con código (ej: US$ 23,53 USD).
     */
    String formatear(double cantidad);

    /**
     * Sobrecarga de formatear que permite elegir si se incluye o no el código ISO.
     *
     * @param cantidad      valor a formatear.
     * @param incluirCodigo true para incluir el código (ej: USD), false para mostrar solo símbolo y número.
     * @return texto legible del monto.
     */
    String formatear(double cantidad, boolean incluirCodigo);
}

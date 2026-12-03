package com.example.model;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Subclase para divisas que normalmente se manejan en valores enteros sin centavos,
 * como el Peso Colombiano, Peso Chileno, Peso Argentino o Yen Japonés.
 */
public class MonedaSinCentavos extends Moneda {

    public MonedaSinCentavos(String codigo, String nombre, String simbolo, double valorDeUnDolar) {
        super(codigo, nombre, simbolo, valorDeUnDolar);
    }

    @Override
    public String obtenerTipoFormato() {
        return "Sin decimales";
    }

    @Override
    public String formatear(double cantidad) {
        return formatear(cantidad, true);
    }

    @Override
    public String formatear(double cantidad, boolean incluirCodigo) {
        NumberFormat formato = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-CO"));
        formato.setMaximumFractionDigits(0);
        String base = getSimbolo() + " " + formato.format(Math.round(cantidad));
        return incluirCodigo ? base + " " + getCodigo() : base;
    }
}

package com.example.model;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Subclase para divisas que se expresan normalmente con 2 decimales (centavos),
 * como el Dólar, Euro, Libra Esterlina o Peso Mexicano.
 */
public class MonedaConCentavos extends Moneda {

    public MonedaConCentavos(String codigo, String nombre, String simbolo, double valorDeUnDolar) {
        super(codigo, nombre, simbolo, valorDeUnDolar);
    }

    @Override
    public String obtenerTipoFormato() {
        return "Con decimales";
    }

    @Override
    public String formatear(double cantidad) {
        return formatear(cantidad, true);
    }

    @Override
    public String formatear(double cantidad, boolean incluirCodigo) {
        NumberFormat formato = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-CO"));
        formato.setMinimumFractionDigits(2);
        formato.setMaximumFractionDigits(2);
        String base = getSimbolo() + " " + formato.format(cantidad);
        return incluirCodigo ? base + " " + getCodigo() : base;
    }
}

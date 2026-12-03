package com.example.model;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Representa el resultado inmutable de una conversión realizada en la aplicación.
 * Sus campos son private final y solo expone getters para garantizar integridad.
 */
public class RegistroConversion {

    private static final DateTimeFormatter FORMATO_HORA =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    private final Moneda origen;
    private final Moneda destino;
    private final double cantidadOrigen;
    private final double cantidadDestino;
    private final double tasa;
    private final LocalDateTime fechaHora;

    public RegistroConversion(Moneda origen, Moneda destino, double cantidadOrigen,
                              double cantidadDestino, double tasa, LocalDateTime fechaHora) {
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Las monedas de origen y destino son obligatorias.");
        }
        if (cantidadOrigen <= 0 || cantidadDestino <= 0 || tasa <= 0) {
            throw new IllegalArgumentException("Los montos y la tasa de conversión deben ser mayores a cero.");
        }
        this.origen = origen;
        this.destino = destino;
        this.cantidadOrigen = cantidadOrigen;
        this.cantidadDestino = cantidadDestino;
        this.tasa = tasa;
        this.fechaHora = (fechaHora != null) ? fechaHora : LocalDateTime.now();
    }

    public Moneda getOrigen() {
        return origen;
    }

    public Moneda getDestino() {
        return destino;
    }

    public double getCantidadOrigen() {
        return cantidadOrigen;
    }

    public double getCantidadDestino() {
        return cantidadDestino;
    }

    public double getTasa() {
        return tasa;
    }

    public String getHoraFormateada() {
        return fechaHora.format(FORMATO_HORA);
    }

    public String getOrigenFormateado() {
        return origen.formatear(cantidadOrigen);
    }

    public String getDestinoFormateado() {
        return destino.formatear(cantidadDestino);
    }

    public String getTasaFormateada() {
        NumberFormat formato = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-CO"));
        if (tasa < 1.0) {
            formato.setMinimumFractionDigits(4);
            formato.setMaximumFractionDigits(6);
        } else {
            formato.setMinimumFractionDigits(2);
            formato.setMaximumFractionDigits(2);
        }
        return "1 " + origen.getCodigo() + " = " + formato.format(tasa) + " " + destino.getCodigo();
    }
}

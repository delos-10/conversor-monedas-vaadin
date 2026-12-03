package com.example.model;

import java.util.Objects;

/**
 * Clase abstracta base que modela una moneda del mundo.
 * Comparte estado, constructor, encapsulamiento y conversión base,
 * delegando el formato específico a cada subclase concreta (polimorfismo).
 */
public abstract class Moneda implements Convertible {

    private String codigo;
    private String nombre;
    private String simbolo;
    private double valorDeUnDolar;

    protected Moneda(String codigo, String nombre, String simbolo, double valorDeUnDolar) {
        setCodigo(codigo);
        setNombre(nombre);
        setSimbolo(simbolo);
        setValorDeUnDolar(valorDeUnDolar);
    }

    /**
     * Contrato obligatorio: cada subclase concreta debe indicar su categoría de formato.
     *
     * @return categoría de formato de la moneda.
     */
    public abstract String obtenerTipoFormato();

    @Override
    public double convertirADolares(double cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        return cantidad / valorDeUnDolar;
    }

    @Override
    public double convertirDesdeDolares(double dolares) {
        if (dolares < 0) {
            throw new IllegalArgumentException("La cantidad en dólares no puede ser negativa.");
        }
        return dolares * valorDeUnDolar;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código de la moneda es obligatorio.");
        }
        this.codigo = codigo.trim().toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la moneda es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        if (simbolo == null || simbolo.isBlank()) {
            throw new IllegalArgumentException("El símbolo de la moneda es obligatorio.");
        }
        this.simbolo = simbolo.trim();
    }

    public double getValorDeUnDolar() {
        return valorDeUnDolar;
    }

    public void setValorDeUnDolar(double valorDeUnDolar) {
        if (valorDeUnDolar <= 0) {
            throw new IllegalArgumentException("La tasa respecto al dólar debe ser mayor a cero.");
        }
        this.valorDeUnDolar = valorDeUnDolar;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + simbolo + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Moneda otra)) return false;
        return Objects.equals(codigo, otra.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}

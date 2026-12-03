package com.example.service;

import com.example.model.Moneda;
import com.example.model.MonedaConCentavos;
import com.example.model.MonedaSinCentavos;
import com.example.model.RegistroConversion;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Capa de servicio encargada de administrar el catálogo polimórfico de monedas
 * en un arreglo del tipo padre (Moneda[]), realizar conversiones exactas
 * (incluyendo sobrecarga de métodos) y mantener el historial en memoria.
 */
@Service
public class ConversorService {

    /**
     * Arreglo del tipo padre que almacena indistintamente objetos hijos
     * MonedaSinCentavos y MonedaConCentavos.
     */
    private final Moneda[] monedas;
    private final List<RegistroConversion> historial = new ArrayList<>();

    public ConversorService() {
        this.monedas = cargarMonedas();
    }

    /**
     * Inicializa el catálogo con 14 monedas usando un arreglo polimórfico Moneda[].
     */
    private Moneda[] cargarMonedas() {
        return new Moneda[] {
                new MonedaSinCentavos("COP", "Peso Colombiano", "$", 4250.0),
                new MonedaConCentavos("USD", "Dólar Estadounidense", "US$", 1.0),
                new MonedaConCentavos("EUR", "Euro", "€", 0.92),
                new MonedaConCentavos("GBP", "Libra Esterlina", "£", 0.79),
                new MonedaConCentavos("MXN", "Peso Mexicano", "MX$", 20.10),
                new MonedaConCentavos("BRL", "Real Brasileño", "R$", 5.80),
                new MonedaConCentavos("CAD", "Dólar Canadiense", "CA$", 1.40),
                new MonedaConCentavos("CHF", "Franco Suizo", "CHF", 0.88),
                new MonedaConCentavos("PEN", "Sol Peruano", "S/", 3.75),
                new MonedaConCentavos("AUD", "Dólar Australiano", "A$", 1.54),
                new MonedaSinCentavos("ARS", "Peso Argentino", "AR$", 1010.0),
                new MonedaSinCentavos("CLP", "Peso Chileno", "CL$", 975.0),
                new MonedaSinCentavos("JPY", "Yen Japonés", "¥", 154.0),
                new MonedaSinCentavos("KRW", "Won Surcoreano", "₩", 1395.0)
        };
    }

    /**
     * Devuelve una copia defensiva del arreglo del tipo padre Moneda[].
     */
    public Moneda[] obtenerArregloMonedas() {
        return Arrays.copyOf(monedas, monedas.length);
    }

    /**
     * Expone el catálogo de monedas como lista inmodificable para los ComboBox de Vaadin.
     */
    public List<Moneda> obtenerMonedas() {
        return Collections.unmodifiableList(Arrays.asList(monedas));
    }

    /**
     * Busca una moneda por su código recorriendo el arreglo Moneda[].
     * Si no existe, retorna la moneda por defecto (COP).
     */
    public Moneda buscarPorCodigo(String codigo) {
        if (codigo != null) {
            for (Moneda moneda : monedas) {
                if (moneda.getCodigo().equalsIgnoreCase(codigo.trim())) {
                    return moneda;
                }
            }
        }
        return monedas[0];
    }

    private Moneda obtenerMonedaObligatoria(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código de moneda no puede estar vacío.");
        }
        for (Moneda moneda : monedas) {
            if (moneda.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return moneda;
            }
        }
        throw new IllegalArgumentException("No existe una moneda registrada con el código: " + codigo);
    }

    /**
     * Convierte exactamente una cantidad entre dos objetos Moneda sin aplicar comisiones
     * y agrega el resultado al historial.
     */
    public RegistroConversion convertir(double cantidad, Moneda origen, Moneda destino) {
        if (cantidad <= 0 || Double.isNaN(cantidad) || Double.isInfinite(cantidad)) {
            throw new IllegalArgumentException("Ingresa una cantidad numérica mayor a cero.");
        }
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Debes seleccionar la moneda de origen y destino.");
        }
        if (origen.equals(destino)) {
            throw new IllegalArgumentException("Selecciona dos monedas diferentes para convertir.");
        }

        double enDolares = origen.convertirADolares(cantidad);
        double resultado = destino.convertirDesdeDolares(enDolares);
        double tasaDirecta = destino.convertirDesdeDolares(origen.convertirADolares(1.0));

        RegistroConversion registro = new RegistroConversion(
                origen, destino, cantidad, resultado, tasaDirecta, LocalDateTime.now()
        );
        historial.add(0, registro);
        return registro;
    }

    /**
     * Sobrecarga de convertir que realiza la misma operación recibiendo
     * los códigos ISO de las monedas (por ejemplo "COP" y "USD").
     */
    public RegistroConversion convertir(double cantidad, String codigoOrigen, String codigoDestino) {
        Moneda origen = obtenerMonedaObligatoria(codigoOrigen);
        Moneda destino = obtenerMonedaObligatoria(codigoDestino);
        return convertir(cantidad, origen, destino);
    }

    public List<RegistroConversion> listarHistorial() {
        return Collections.unmodifiableList(historial);
    }

    /**
     * Filtra el historial por código o nombre de moneda (origen o destino).
     */
    public List<RegistroConversion> filtrarHistorial(String texto) {
        if (texto == null || texto.isBlank()) {
            return listarHistorial();
        }
        String filtro = texto.trim().toLowerCase();
        return historial.stream()
                .filter(r -> r.getOrigen().getCodigo().toLowerCase().contains(filtro)
                        || r.getOrigen().getNombre().toLowerCase().contains(filtro)
                        || r.getDestino().getCodigo().toLowerCase().contains(filtro)
                        || r.getDestino().getNombre().toLowerCase().contains(filtro))
                .toList();
    }

    public void limpiarHistorial() {
        historial.clear();
    }
}

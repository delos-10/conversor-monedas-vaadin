# Conversor de Monedas (Java 25 + Spring Boot + Vaadin + POO)

Proyecto integrador del **Grupo 4** desarrollado en **Java**, **Spring Boot** y **Vaadin** que convierte cantidades exactas entre **14 divisas internacionales** (182 combinaciones directas usando el USD como moneda puente) con historial filtrable en tiempo real.

## Video de Sustentación

▶️ **[Ver video de sustentación — Grupo 4](https://youtu.be/N1xPrKtMLzM)**

---

## Integrantes — Grupo 4

- **Juan De Los Rios**
- **Sebastian Ricardo**
- **Kleyder Lopez**

## Monedas disponibles

`COP` (Peso Colombiano), `USD` (Dólar Estadounidense), `EUR` (Euro), `GBP` (Libra Esterlina), `MXN` (Peso Mexicano), `BRL` (Real Brasileño), `CAD` (Dólar Canadiense), `CHF` (Franco Suizo), `PEN` (Sol Peruano), `AUD` (Dólar Australiano), `ARS` (Peso Argentino), `CLP` (Peso Chileno), `JPY` (Yen Japonés) y `KRW` (Won Surcoreano).

## Arquitectura del proyecto

```text
src/main/java/com/example/
├── Application.java                   # Punto de entrada Spring Boot + Vaadin
├── model/
│   ├── Convertible.java               # Interfaz con contrato de conversión y formato (sobrecargado)
│   ├── Moneda.java                    # Clase abstracta base con encapsulamiento y método abstracto
│   ├── MonedaConCentavos.java         # Subclase: formato con 2 decimales (USD, EUR, MXN, etc.)
│   ├── MonedaSinCentavos.java         # Subclase: formato entero sin decimales (COP, JPY, ARS, etc.)
│   └── RegistroConversion.java        # Objeto inmutable para cada registro del historial
├── service/
│   └── ConversorService.java          # Catálogo en arreglo Moneda[], sobrecarga convertir() e historial
└── ui/
    └── MainView.java                  # Interfaz web en Vaadin (TextField, ComboBox, Button, Grid)
```

## Cumplimiento de los 10 Criterios de Evaluación POO

| # | Criterio | Implementación en el proyecto |
| :-: | :--- | :--- |
| 1 | **Cohesión de clase** | Responsabilidades claras y separadas en capas (`model`, `service`, `ui`). |
| 2 | **Instanciación limpia** | Constructores en `Moneda` y `RegistroConversion` que validan y dejan cada objeto en estado válido desde su creación. |
| 3 | **Ocultación de datos** | Campos `private` en todas las clases; `RegistroConversion` usa `private final` sin setters innecesarios. |
| 4 | **Relación "es un"** | `MonedaConCentavos` y `MonedaSinCentavos` extienden de `Moneda` con `extends` y `super(...)`. |
| 5 | **Sobrescritura fiel** | Uso de `@Override` en `formatear()`, `obtenerTipoFormato()`, `convertirADolares()`, `convertirDesdeDolares()`, `toString()` y `equals()`. |
| 6 | **Sobrecarga con sentido** | `ConversorService.convertir(double, Moneda, Moneda)` y `convertir(double, String, String)`; además de `formatear(double)` y `formatear(double, boolean)` en `Convertible` y las subclases de `Moneda`. |
| 7 | **Interfaces para capacidades** | Interfaz `Convertible` que define el contrato de conversión y formato. |
| 8 | **Clases abstractas para base común** | `abstract class Moneda` comparte atributos, validaciones y fórmulas matemáticas comunes. |
| 9 | **Contrato obligatorio** | Método abstracto sin cuerpo `public abstract String obtenerTipoFormato();` en `Moneda`. |
| 10 | **Arreglo del tipo padre** | `private final Moneda[] monedas;` en `ConversorService` guarda objetos `MonedaSinCentavos` y `MonedaConCentavos` en un mismo arreglo polimórfico. |

## Requisitos y ejecución

- **JDK 25** (Amazon Corretto 25 o compatible).
- Incluye Maven Wrapper (`mvnw` / `mvnw.cmd`) con corrección para rutas con espacios en Windows.

Desde la carpeta raíz del proyecto (`app`):

**Windows (CMD o PowerShell):**
```cmd
.\mvnw.cmd
```

**Linux / macOS / Git Bash:**
```bash
./mvnw
```

Al finalizar el arranque, abre **http://localhost:8080** en tu navegador.

---

## Captura del proyecto

<img width="2880" height="1612" alt="image" src="https://github.com/user-attachments/assets/7c32de9e-3945-416e-b9b6-9a14848bb41a" />


package com.example.ui;

import com.example.model.Moneda;
import com.example.model.RegistroConversion;
import com.example.service.ConversorService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

/**
 * Vista principal del Conversor de Monedas construida con Vaadin.
 * Mantiene separada la interfaz gráfica de la lógica de conversión en ConversorService.
 */
@Route("")
@PageTitle("Conversor de Monedas")
public class MainView extends VerticalLayout {

    private final ConversorService conversorService;

    // Componentes del conversor
    private final TextField cantidadField = new TextField("Cantidad");
    private final ComboBox<Moneda> origenCombo = new ComboBox<>("De (Moneda origen)");
    private final ComboBox<Moneda> destinoCombo = new ComboBox<>("A (Moneda destino)");
    private final Button intercambiarBtn = new Button("⇄");
    private final Button convertirBtn = new Button("Convertir");
    private final Button limpiarBtn = new Button("Limpiar");

    // Resultado
    private final Span resultadoTexto = new Span("Ingresa una cantidad y haz clic en Convertir");
    private final Span tasaTexto = new Span("Tasa de cambio: --");

    // Historial
    private final TextField buscarHistorialField = new TextField("Buscar en historial");
    private final Button limpiarHistorialBtn = new Button("Limpiar historial");
    private final Grid<RegistroConversion> gridHistorial = new Grid<>(RegistroConversion.class, false);

    public MainView(ConversorService conversorService) {
        this.conversorService = conversorService;

        setWidthFull();
        setPadding(true);
        setSpacing(true);
        addClassName("main-view");

        add(
                construirEncabezado(),
                construirPanelConversor(),
                construirPanelHistorial()
        );

        configurarEventos();
        inicializarValores();
    }

    private VerticalLayout construirEncabezado() {
        H1 titulo = new H1("Conversor de Monedas");
        titulo.addClassName("app-title");

        Paragraph subtitulo = new Paragraph(
                "Convierte exactamente entre Pesos Colombianos, Dólares, Euros y otras 11 divisas."
        );
        subtitulo.addClassName("app-subtitle");

        VerticalLayout header = new VerticalLayout(titulo, subtitulo);
        header.setPadding(false);
        header.setSpacing(false);
        return header;
    }

    private VerticalLayout construirPanelConversor() {
        cantidadField.setPlaceholder("Ej: 100000 o 50.5");
        cantidadField.setClearButtonVisible(true);
        cantidadField.setWidth("220px");

        origenCombo.setItems(conversorService.obtenerMonedas());
        origenCombo.setWidth("280px");

        destinoCombo.setItems(conversorService.obtenerMonedas());
        destinoCombo.setWidth("280px");

        intercambiarBtn.getElement().setAttribute("title", "Intercambiar monedas");

        HorizontalLayout filaCampos = new HorizontalLayout(
                cantidadField, origenCombo, intercambiarBtn, destinoCombo
        );
        filaCampos.setWidthFull();
        filaCampos.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.END);
        filaCampos.addClassName("converter-row");

        convertirBtn.addThemeName("primary");

        HorizontalLayout filaBotones = new HorizontalLayout(convertirBtn, limpiarBtn);

        resultadoTexto.addClassName("result-main");
        tasaTexto.addClassName("result-rate");

        Div cajaResultado = new Div(resultadoTexto, tasaTexto);
        cajaResultado.addClassName("result-box");

        VerticalLayout tarjeta = new VerticalLayout(filaCampos, filaBotones, cajaResultado);
        tarjeta.setWidthFull();
        tarjeta.setPadding(true);
        tarjeta.setSpacing(true);
        tarjeta.addClassName("card-panel");
        return tarjeta;
    }

    private VerticalLayout construirPanelHistorial() {
        H2 titulo = new H2("Historial de conversiones");

        buscarHistorialField.setPlaceholder("Ej: USD, EUR, Peso...");
        buscarHistorialField.setClearButtonVisible(true);
        buscarHistorialField.setValueChangeMode(ValueChangeMode.EAGER);

        limpiarHistorialBtn.addThemeName("error");

        HorizontalLayout barra = new HorizontalLayout(buscarHistorialField, limpiarHistorialBtn);
        barra.setWidthFull();
        barra.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.END);
        barra.setFlexGrow(1, buscarHistorialField);

        gridHistorial.addColumn(RegistroConversion::getHoraFormateada)
                .setHeader("Hora")
                .setAutoWidth(true);
        gridHistorial.addColumn(RegistroConversion::getOrigenFormateado)
                .setHeader("Monto origen")
                .setAutoWidth(true);
        gridHistorial.addColumn(RegistroConversion::getDestinoFormateado)
                .setHeader("Resultado exacto")
                .setAutoWidth(true);
        gridHistorial.addColumn(RegistroConversion::getTasaFormateada)
                .setHeader("Tasa aplicada")
                .setAutoWidth(true);
        gridHistorial.addColumn(r -> r.getDestino().obtenerTipoFormato())
                .setHeader("Formato destino")
                .setAutoWidth(true);

        gridHistorial.setWidthFull();
        gridHistorial.setHeight("300px");
        gridHistorial.addThemeName("row-stripes");

        VerticalLayout tarjeta = new VerticalLayout(titulo, barra, gridHistorial);
        tarjeta.setWidthFull();
        tarjeta.setPadding(true);
        tarjeta.setSpacing(true);
        tarjeta.addClassName("card-panel");
        return tarjeta;
    }

    private void configurarEventos() {
        convertirBtn.addClickListener(e -> realizarConversion());

        intercambiarBtn.addClickListener(e -> {
            Moneda origen = origenCombo.getValue();
            Moneda destino = destinoCombo.getValue();
            origenCombo.setValue(destino);
            destinoCombo.setValue(origen);
        });

        limpiarBtn.addClickListener(e -> inicializarValores());

        buscarHistorialField.addValueChangeListener(e -> refrescarHistorial());

        limpiarHistorialBtn.addClickListener(e -> {
            conversorService.limpiarHistorial();
            buscarHistorialField.clear();
            refrescarHistorial();
            mostrarNotificacion("Historial limpiado.", false);
        });
    }

    private void inicializarValores() {
        cantidadField.setValue("100000");
        origenCombo.setValue(conversorService.buscarPorCodigo("COP"));
        destinoCombo.setValue(conversorService.buscarPorCodigo("USD"));
        resultadoTexto.setText("Ingresa una cantidad y haz clic en Convertir");
        tasaTexto.setText("Tasa de cambio: --");
    }

    private void realizarConversion() {
        try {
            double cantidad = leerCantidad(cantidadField.getValue());
            RegistroConversion registro = conversorService.convertir(
                    cantidad, origenCombo.getValue(), destinoCombo.getValue()
            );

            resultadoTexto.setText(
                    registro.getOrigenFormateado() + "  =  " + registro.getDestinoFormateado()
            );
            tasaTexto.setText("Tasa exacta: " + registro.getTasaFormateada());

            refrescarHistorial();
            mostrarNotificacion("Conversión realizada correctamente.", false);
        } catch (IllegalArgumentException ex) {
            mostrarNotificacion(ex.getMessage(), true);
        }
    }

    private double leerCantidad(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Debes escribir una cantidad para convertir.");
        }
        String normalizado = texto.trim().replace(" ", "").replace(",", ".");
        try {
            return Double.parseDouble(normalizado);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Ingresa solo números válidos (ej: 50000 o 25.5).");
        }
    }

    private void refrescarHistorial() {
        gridHistorial.setItems(
                conversorService.filtrarHistorial(buscarHistorialField.getValue())
        );
    }

    private void mostrarNotificacion(String mensaje, boolean esError) {
        Notification notification = Notification.show(mensaje, 3000, Notification.Position.TOP_END);
        notification.addThemeName(esError ? "error" : "success");
    }
}

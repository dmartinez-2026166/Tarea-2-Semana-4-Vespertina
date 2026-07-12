package com.diegomartinez.view;

import com.diegomartinez.model.Empleado;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class RegistroView {

    private static RegistroView instanciaRegistroView;
    private Pane instanciaPanel;
    private ComboBox<Empleado> cmbTipoEmpleado;
    private VBox cajaVertical;
    private Label lblTipoEmpleado;
    private GridPane formulario;

    // Atributos de Empleado
    private Label lblNombres;
    private Label lblApellidos;
    private TextField txtNombres;
    private TextField txtApellidos;

    // Atributos de Asalariado
    private Label lblSueldoMensual;
    private TextField txtSueldoMensual;

    // Atributos de Comisionista
    private Label lblVentasTotales;
    private Label lblPorcentajeComision;
    private TextField txtVentasTotales;
    private TextField txtPorcentajeComision;

    // Atributos de Empleado por horas
    private Label lblCostoHora;
    private Label lblHorasTrabajadas;
    private TextField txtCostoHora;
    private TextField txtHorasTrabajadas;

    private Button btnGuardar;
    private Button btnLimpiar;

    public RegistroView() {
        construirVista();
    }

    public void construirVista() {
        instanciaPanel = new Pane();
        cajaVertical = new VBox(10);
        cmbTipoEmpleado = new ComboBox<>();
        lblTipoEmpleado = new Label("Seleccione el objeto a crear");
        formulario = new GridPane();

        formulario.setHgap(15);
        formulario.setVgap(10);

        try {
            String css = this.getClass().getResource("/com/diegomartinez/styles/estilos.css").toExternalForm();
            instanciaPanel.getStylesheets().add(css);
        } catch (NullPointerException e) {
            System.out.println("Error: No se encontró el archivo CSS en ResumenView.");
        }

        // Inicializar los componentes de Empleado
        lblNombres = new Label("Nombres:");
        txtNombres = new TextField();
        lblApellidos = new Label("Apellidos:");
        txtApellidos = new TextField();

        // Inicializar los componentes de Empleado Asalariado
        lblSueldoMensual = new Label("Sueldo Mensual:");
        txtSueldoMensual = new TextField();

        // Inicializar los componentes de Empleado Comisionista
        lblVentasTotales = new Label("Total de Ventas:");
        txtVentasTotales = new TextField();
        lblPorcentajeComision = new Label("Porcentaje de Comisión:");
        txtPorcentajeComision = new TextField();

        // Inicializar los componentes de Empleado Por Horas
        lblCostoHora = new Label("Costo por hora:");
        txtCostoHora = new TextField();
        lblHorasTrabajadas = new Label("Horas trabajadas:");
        txtHorasTrabajadas = new TextField();

        // Inicializar los botones
        btnGuardar = new Button("Guardar");
        btnLimpiar = new Button("Limpiar");

        // GRIDPANE AGREGADO AL FORMULARIO
        // Fila 0: Nombres
        formulario.add(lblNombres, 0, 0);
        formulario.add(txtNombres, 1, 0);

        // Fila 1: Apellidos
        formulario.add(lblApellidos, 0, 1);
        formulario.add(txtApellidos, 1, 1);

        // Fila 2: Asalariado
        formulario.add(lblSueldoMensual, 0, 2);
        formulario.add(txtSueldoMensual, 1, 2);

        // Fila 3: Comisionista (Ventas)
        formulario.add(lblVentasTotales, 0, 3);
        formulario.add(txtVentasTotales, 1, 3);

        // Fila 4: Comisionista (Porcentaje)
        formulario.add(lblPorcentajeComision, 0, 4);
        formulario.add(txtPorcentajeComision, 1, 4);

        // Fila 5: Por Horas (Costo)
        formulario.add(lblCostoHora, 0, 5);
        formulario.add(txtCostoHora, 1, 5);

        // Fila 6: Por Horas (Horas)
        formulario.add(lblHorasTrabajadas, 0, 6);
        formulario.add(txtHorasTrabajadas, 1, 6);

        // Fila 7: Botones de Acción
        formulario.add(btnGuardar, 0, 7);
        formulario.add(btnLimpiar, 1, 7);

        // Empaquetado final de los layouts
        cajaVertical.getChildren().addAll(lblTipoEmpleado, cmbTipoEmpleado, formulario);
        instanciaPanel.getChildren().add(cajaVertical);

        // Clases del CSS
        cajaVertical.getStyleClass().add("vbox-container");
        formulario.getStyleClass().add("grid-formulario");
    }

    // ==========================================
    // GETTERS Y SETTERS
    // ==========================================
    public static RegistroView getInstanciaRegistroView() {
        if (instanciaRegistroView == null) {
            instanciaRegistroView = new RegistroView();
        }
        return instanciaRegistroView;
    }

    public ComboBox<Empleado> getCmbTipoEmpleado() {
        return cmbTipoEmpleado;
    }

    public void setCmbTipoEmpleado(ComboBox<Empleado> cmbTipoEmpleado) {
        this.cmbTipoEmpleado = cmbTipoEmpleado;
    }

    public ComboBox<Empleado> getCmbTipoPersona() {
        return cmbTipoEmpleado;
    }

    public VBox getCajaVertical() {
        return cajaVertical;
    }

    public void setCajaVertical(VBox cajaVertical) {
        this.cajaVertical = cajaVertical;
    }

    public Label getLblTipoEmpleado() {
        return lblTipoEmpleado;
    }

    public void setLblTipoEmpleado(Label lblTipoEmpleado) {
        this.lblTipoEmpleado = lblTipoEmpleado;
    }

    public GridPane getFormulario() {
        return formulario;
    }

    public void setFormulario(GridPane formulario) {
        this.formulario = formulario;
    }

    public Pane getInstanciaPanel() {
        return instanciaPanel;
    }

    public Label getLblNombres() {
        return lblNombres;
    }

    public void setLblNombres(Label lblNombres) {
        this.lblNombres = lblNombres;
    }

    public Label getLblApellidos() {
        return lblApellidos;
    }

    public void setLblApellidos(Label lblApellidos) {
        this.lblApellidos = lblApellidos;
    }

    public TextField getTxtNombres() {
        return txtNombres;
    }

    public void setTxtNombres(TextField txtNombres) {
        this.txtNombres = txtNombres;
    }

    public TextField getTxtApellidos() {
        return txtApellidos;
    }

    public void setTxtApellidos(TextField txtApellidos) {
        this.txtApellidos = txtApellidos;
    }

    public Label getLblSueldoMensual() {
        return lblSueldoMensual;
    }

    public void setLblSueldoMensual(Label lblSueldoMensual) {
        this.lblSueldoMensual = lblSueldoMensual;
    }

    public TextField getTxtSueldoMensual() {
        return txtSueldoMensual;
    }

    public void setTxtSueldoMensual(TextField txtSueldoMensual) {
        this.txtSueldoMensual = txtSueldoMensual;
    }

    public Label getLblVentasTotales() {
        return lblVentasTotales;
    }

    public void setLblVentasTotales(Label lblVentasTotales) {
        this.lblVentasTotales = lblVentasTotales;
    }

    public Label getLblPorcentajeComision() {
        return lblPorcentajeComision;
    }

    public void setLblPorcentajeComision(Label lblPorcentajeComision) {
        this.lblPorcentajeComision = lblPorcentajeComision;
    }

    public TextField getTxtVentasTotales() {
        return txtVentasTotales;
    }

    public void setTxtVentasTotales(TextField txtVentasTotales) {
        this.txtVentasTotales = txtVentasTotales;
    }

    public TextField getTxtPorcentajeComision() {
        return txtPorcentajeComision;
    }

    public void setTxtPorcentajeComision(TextField txtPorcentajeComision) {
        this.txtPorcentajeComision = txtPorcentajeComision;
    }

    public Label getLblCostoHora() {
        return lblCostoHora;
    }

    public void setLblCostoHora(Label lblCostoHora) {
        this.lblCostoHora = lblCostoHora;
    }

    public Label getLblHorasTrabajadas() {
        return lblHorasTrabajadas;
    }

    public void setLblHorasTrabajadas(Label lblHorasTrabajadas) {
        this.lblHorasTrabajadas = lblHorasTrabajadas;
    }

    public TextField getTxtCostoHora() {
        return txtCostoHora;
    }

    public void setTxtCostoHora(TextField txtCostoHora) {
        this.txtCostoHora = txtCostoHora;
    }

    public TextField getTxtHorasTrabajadas() {
        return txtHorasTrabajadas;
    }

    public void setTxtHorasTrabajadas(TextField txtHorasTrabajadas) {
        this.txtHorasTrabajadas = txtHorasTrabajadas;
    }

    public Button getBtnGuardar() {
        return btnGuardar;
    }

    public void setBtnGuardar(Button btnGuardar) {
        this.btnGuardar = btnGuardar;
    }

    public Button getBtnLimpiar() {
        return btnLimpiar;
    }

    public void setBtnLimpiar(Button btnLimpiar) {
        this.btnLimpiar = btnLimpiar;
    }
}

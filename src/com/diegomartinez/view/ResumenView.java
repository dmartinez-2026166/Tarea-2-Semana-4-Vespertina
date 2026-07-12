package com.diegomartinez.view;

import com.diegomartinez.model.Empleado;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class ResumenView {
    private static ResumenView instanciaResumenView;
    private static Pane instanciaPanel;
    private TableView <Empleado> tblEmpleados;
    private TableColumn <Empleado, String>colNombres;
    private TableColumn <Empleado, String> colApellidos;
    private VBox cajaVertical;
    
    private ResumenView() {
        construirVista();
    }

    public void construirVista() {
        instanciaPanel = new Pane();
        cajaVertical = new VBox();
        
        tblEmpleados = new TableView<>();
        
        colNombres = new TableColumn<>("Nombres");
        colApellidos = new TableColumn<>("Apellidos");
        
        tblEmpleados.getColumns().add(colNombres);
        tblEmpleados.getColumns().add(colApellidos);
        
        cajaVertical.getChildren().add(tblEmpleados);
        instanciaPanel.getChildren().add(cajaVertical);
    }
    
    public static ResumenView getInstanciaResumenView() {
        if (instanciaResumenView == null) {
            instanciaResumenView = new ResumenView();
        }
        return instanciaResumenView;
    }

    public static Pane getInstanciaPanel() {
        return instanciaPanel;
    }

    public static void setInstanciaPanel(Pane instanciaPanel) {
        ResumenView.instanciaPanel = instanciaPanel;
    }

    public TableView<Empleado> getTblEmpleados() {
        return tblEmpleados;
    }

    public void setTblEmpleados(TableView<Empleado> tblEmpleados) {
        this.tblEmpleados = tblEmpleados;
    }

    public TableColumn<Empleado, String> getColNombres() {
        return colNombres;
    }

    public void setColNombres(TableColumn<Empleado, String> colNombres) {
        this.colNombres = colNombres;
    }

    public TableColumn<Empleado, String> getColApellidos() {
        return colApellidos;
    }

    public void setColApellidos(TableColumn<Empleado, String> colApellidos) {
        this.colApellidos = colApellidos;
    }

    public VBox getCajaVertical() {
        return cajaVertical;
    }

    public void setCajaVertical(VBox cajaVertical) {
        this.cajaVertical = cajaVertical;
    }
    
    
}

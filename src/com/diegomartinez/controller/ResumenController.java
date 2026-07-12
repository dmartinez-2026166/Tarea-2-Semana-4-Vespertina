package com.diegomartinez.controller;

import com.diegomartinez.model.Empleado;
import com.diegomartinez.view.ResumenView;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

public class ResumenController {
    private final ResumenView resumenView;
    private ObservableList <Empleado> listaObservableEmpleados;
    
    public ResumenController(ResumenView instanciaResumenView) {
        this.resumenView = instanciaResumenView;
        construirColumnas();
        cargarDatos();
        construirAcciones();
    }
    
    public void construirColumnas() {
        this.resumenView.getColNombres().setCellValueFactory(
                new PropertyValueFactory<Empleado, String>("nombres")
        );

        this.resumenView.getColApellidos().setCellValueFactory(
                new PropertyValueFactory<Empleado, String>("apellidos")
        );
    }
    
    public void cargarDatos() {
        ArrayList <Empleado> listaRegistroPersonas = RegistroController.getListaRegistroPersonas();
        listaObservableEmpleados = FXCollections.observableArrayList(listaRegistroPersonas);
        this.resumenView.getTblEmpleados().setItems(listaObservableEmpleados);
    }

    public void construirAcciones() {
        
    }
}

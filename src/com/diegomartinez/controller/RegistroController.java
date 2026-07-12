package com.diegomartinez.controller;

import com.diegomartinez.model.Empleado;
import com.diegomartinez.model.Asalariado;
import com.diegomartinez.model.Comisionista;
import com.diegomartinez.model.PorHoras;
import com.diegomartinez.view.RegistroView;
import com.diegomartinez.view.ResumenView;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javax.swing.JOptionPane;

public class RegistroController {

    private final RegistroView registroView;
    private ArrayList<Empleado> listaEmpleado; 
    private static ArrayList<Empleado> listaRegistroEmpleados;

    public RegistroController(RegistroView registroView) {
        this.registroView = registroView;
        cargarDatos();
        construirComboBox();
        construirAcciones();
        
        validarCampos(null);
    }

    public void cargarDatos() {
        Asalariado empleadoAsalariado = new Asalariado();
        Comisionista empleadoComisionista = new Comisionista();
        PorHoras empleadoPorHoras = new PorHoras();

        listaEmpleado = new ArrayList<>();
        listaEmpleado.add(empleadoAsalariado);
        listaEmpleado.add(empleadoComisionista);
        listaEmpleado.add(empleadoPorHoras);

        listaRegistroEmpleados = new ArrayList<>();
    }

    public void construirComboBox() {
        this.registroView.getCmbTipoEmpleado().setItems(FXCollections.observableArrayList(listaEmpleado));
    }

    public void construirAcciones() {
        this.registroView.getCmbTipoEmpleado().setOnAction(
                (evento) -> {
                    validarCampos(this.registroView.getCmbTipoEmpleado().getValue());
                }
        );

        this.registroView.getBtnGuardar().setOnAction(
                (evento) -> {
                    guardarPersona();
                }
        );
    }

    public void guardarPersona() {
        if (this.registroView.getCmbTipoEmpleado().getValue() == null) {
            JOptionPane.showMessageDialog(null, "Tienes que elegir el objeto a crear");
            return;
        }

        Empleado seleccionado = this.registroView.getCmbTipoEmpleado().getValue();

        if (seleccionado instanceof Asalariado) {
            Asalariado nuevoAsalariado = new Asalariado();
            nuevoAsalariado.setNombres(this.registroView.getTxtNombres().getText());
            nuevoAsalariado.setApellidos(this.registroView.getTxtApellidos().getText());
            nuevoAsalariado.setSueldoMensual(Double.parseDouble(this.registroView.getTxtSueldoMensual().getText()));

            listaRegistroEmpleados.add(nuevoAsalariado);

        } else if (seleccionado instanceof Comisionista) { 
            Comisionista nuevoComisionista = new Comisionista();
            nuevoComisionista.setNombres(this.registroView.getTxtNombres().getText());
            nuevoComisionista.setApellidos(this.registroView.getTxtApellidos().getText());
            nuevoComisionista.setVentasTotales(Double.parseDouble(this.registroView.getTxtVentasTotales().getText()));
            nuevoComisionista.setPorcentajeComision(Double.parseDouble(this.registroView.getTxtPorcentajeComision().getText()));

            listaRegistroEmpleados.add(nuevoComisionista);

        } else if (seleccionado instanceof PorHoras) { 
            PorHoras nuevoPorHoras = new PorHoras();
            nuevoPorHoras.setNombres(this.registroView.getTxtNombres().getText());
            nuevoPorHoras.setApellidos(this.registroView.getTxtApellidos().getText());
            nuevoPorHoras.setCostoHora(Double.parseDouble(this.registroView.getTxtCostoHora().getText()));
            nuevoPorHoras.setHorasTrabajadas(Integer.parseInt(this.registroView.getTxtHorasTrabajadas().getText()));

            listaRegistroEmpleados.add(nuevoPorHoras);
        }
        new ResumenController(ResumenView.getInstanciaResumenView().getInstanciaResumenView()).cargarDatos();
        JOptionPane.showMessageDialog(null, "Empleado guardado exitosamente");
    }

    public void validarCampos(Empleado objetoSeleccionado) {
        // Por defecto, apagamos la visibilidad de absolutamente todo lo específico
        // Campos de Asalariado
        this.registroView.getLblSueldoMensual().setVisible(false);
        this.registroView.getTxtSueldoMensual().setVisible(false);
        
        // Campos de Comisionista
        this.registroView.getLblVentasTotales().setVisible(false);
        this.registroView.getTxtVentasTotales().setVisible(false);
        this.registroView.getLblPorcentajeComision().setVisible(false);
        this.registroView.getTxtPorcentajeComision().setVisible(false);
        
        // Campos de Por Horas
        this.registroView.getLblCostoHora().setVisible(false);
        this.registroView.getTxtCostoHora().setVisible(false);
        this.registroView.getLblHorasTrabajadas().setVisible(false);
        this.registroView.getTxtHorasTrabajadas().setVisible(false);

        // Si es null (por ejemplo al arrancar el programa), lo dejamos todo oculto
        if (objetoSeleccionado == null) {
            return;
        }

        // Activamos únicamente los componentes requeridos según el modelo
        if (objetoSeleccionado instanceof Asalariado) {
            this.registroView.getLblSueldoMensual().setVisible(true);
            this.registroView.getTxtSueldoMensual().setVisible(true);

        } else if (objetoSeleccionado instanceof Comisionista) {
            this.registroView.getLblVentasTotales().setVisible(true);
            this.registroView.getTxtVentasTotales().setVisible(true);
            this.registroView.getLblPorcentajeComision().setVisible(true);
            this.registroView.getTxtPorcentajeComision().setVisible(true);

        } else if (objetoSeleccionado instanceof PorHoras) {
            this.registroView.getLblCostoHora().setVisible(true);
            this.registroView.getTxtCostoHora().setVisible(true);
            this.registroView.getLblHorasTrabajadas().setVisible(true);
            this.registroView.getTxtHorasTrabajadas().setVisible(true);
        }
    }

    public static ArrayList<Empleado> getListaRegistroPersonas() {
        return listaRegistroEmpleados;
    }
}
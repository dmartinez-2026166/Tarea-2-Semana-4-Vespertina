package com.diegomartinez.view;

import javafx.scene.control.TabPane;
import javafx.scene.control.Tab;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class VistaPrincipalView {
    private static VistaPrincipalView instanciaVistaPrincipalView;
    private Pane instanciaPanel;
    private VBox cajaVertical;
    private TabPane seccionTabs;
    private Tab tabRegistro;
    private Tab tabResumen;

    private VistaPrincipalView() {
        construirVista();
    }

    public void construirVista() {
        instanciaPanel = new Pane();

        cajaVertical = new VBox(15);
        seccionTabs = new TabPane();

        tabRegistro = new Tab("Registro");
        tabRegistro.setClosable(false);
        tabResumen = new Tab("Resumen");
        tabResumen.setClosable(false);

        seccionTabs.getTabs().addAll(tabRegistro, tabResumen);
        cajaVertical.getChildren().add(seccionTabs);
        instanciaPanel.getChildren().add(cajaVertical);
    }
    
    public static VistaPrincipalView getInstanciaVistaPrincipalView() {
        if (instanciaVistaPrincipalView == null) {
            instanciaVistaPrincipalView = new VistaPrincipalView();
        }
        return instanciaVistaPrincipalView;
    }

    public Pane getInstanciaPanel() {
        return instanciaPanel;
    }

    public void setInstanciaPanel(Pane instanciaPanel) {
        this.instanciaPanel = instanciaPanel;
    }

    public VBox getCajaVertical() {
        return cajaVertical;
    }

    public void setCajaVertical(VBox cajaVertical) {
        this.cajaVertical = cajaVertical;
    }

    public TabPane getSeccionTabs() {
        return seccionTabs;
    }

    public void setSeccionTabs(TabPane seccionTabs) {
        this.seccionTabs = seccionTabs;
    }

    public Tab getTabRegistro() {
        return tabRegistro;
    }

    public void setTabRegistro(Tab tabRegistro) {
        this.tabRegistro = tabRegistro;
    }

    public Tab getTabResumen() {
        return tabResumen;
    }

    public void setTabResumen(Tab tabResumen) {
        this.tabResumen = tabResumen;
    }
    
}

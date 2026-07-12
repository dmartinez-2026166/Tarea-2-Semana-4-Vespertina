package com.diegomartinez.controller;

import com.diegomartinez.view.VistaPrincipalView;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

public class SceneManagerController {
    private static SceneManagerController instanciaSceneManagerController;
    private Stage escenarioPrincipal;

    private SceneManagerController() {

    }
    
    public void cambiarEscenaPrincipal(Pane panelView, int ancho, int alto) {
        try {
            Scene escenaPrincipal = new Scene(panelView, ancho, alto);
            this.escenarioPrincipal.setScene(escenaPrincipal);
            this.escenarioPrincipal.sizeToScene();
            this.escenarioPrincipal.show();
        } catch (NullPointerException objetoNulo) {
            JOptionPane.showMessageDialog(null, "Error objeto nulo cambiar escena");
        }
    }
    
    public void vistaPrincipal() {
        try {
            VistaPrincipalView vistaPrincipal = VistaPrincipalView.getInstanciaVistaPrincipalView();
            cambiarEscenaPrincipal(vistaPrincipal.getInstanciaPanel(), 680, 580);
            new VistaPrincipalController(vistaPrincipal);
        } catch (NullPointerException objetoNulo) {
            JOptionPane.showMessageDialog(null, "Error objeto nulo vista principal");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error padre vista principal");
        }
    }
    
    public static SceneManagerController getInstanciaSceneManagerController() {
        if (instanciaSceneManagerController == null) {
            instanciaSceneManagerController = new SceneManagerController();
        }
        return instanciaSceneManagerController;
    }

    public void setEscenarioPrincipal(Stage escenarioRaiz) {
        this.escenarioPrincipal = escenarioRaiz;
    }
    
}

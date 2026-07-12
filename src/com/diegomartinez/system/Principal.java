package com.diegomartinez.system;

import com.diegomartinez.controller.SceneManagerController;
import javafx.application.Application;
import javafx.stage.Stage;

public class Principal extends Application{

    private Stage escenarioRaiz;
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage escenarioRaiz) {
        SceneManagerController.getInstanciaSceneManagerController().setEscenarioPrincipal(escenarioRaiz);
        SceneManagerController.getInstanciaSceneManagerController().vistaPrincipal();
    }
    
}

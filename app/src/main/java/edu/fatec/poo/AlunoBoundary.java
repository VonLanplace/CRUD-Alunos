package edu.fatec.poo;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;

public class AlunoBoundary extends Application implements EventHandler<ActionEvent> {

    public static void main(String[] args) {
        Application.launch(AlunoBoundary.class, args);
    }

    private AlunoControl control = new AlunoControl();

    @Override
    public void start(Stage stage) throws Exception {
        //TODO

    }

    @Override
    public void handle(ActionEvent e) {
        //TODO
    }

    public void generateTable() {
        //TODO
    }

    public void entityToBoundary(Aluno a) {
        //TODO
    }

    public Aluno boundaryToEntity() {
        //TODO
        return null;
    }
}

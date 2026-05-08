package edu.fatec.poo;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AlunoBoundary extends Application implements EventHandler<ActionEvent> {

    public static void main(String[] args) {
        Application.launch(AlunoBoundary.class, args);
    }

    public static double WHIDTH = 720;
    public static double HEIGHT = 480;
    public static double SPACING = 10;
    public static Insets PADDING = new Insets(10);

    private AlunoControl control = new AlunoControl();

    BorderPane paneMain = new BorderPane();
    GridPane paneTop = new GridPane();

    Label lblId = new Label("Id:");
    TextField txtId = new TextField();

    Label lblRa = new Label("Ra:");
    TextField txtRa = new TextField();

    Label lblNome = new Label("Nome:");
    TextField txtNome = new TextField();

    Label lblNasc = new Label("Nascimento:");
    TextField txtNasc = new TextField();

    Button btnAdicionar = new Button("Adicionar");
    Button btnPesquisar = new Button("Pesquisar");

    TableView<Aluno> tabela = new TableView<>();
    TableColumn<Aluno, String> colId = new TableColumn<>("Id");
    TableColumn<Aluno, String> colRa = new TableColumn<>("Ra");
    TableColumn<Aluno, String> colNome = new TableColumn<>("Nome");
    TableColumn<Aluno, String> colNasc = new TableColumn<>("Nascimento");


    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void start(Stage stage) throws Exception {
        generateTable();

        btnAdicionar.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            try {
                control.adicionar(boundaryToEntity());
            } catch (Exception t) {
                new Alert(Alert.AlertType.ERROR, t.getMessage()).showAndWait();
            }
        });
        btnPesquisar.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            entityToBoundary(
                    control.pesqusarPorNome(txtNome.getText()).getFirst()
            );
        });

        paneTop.setPadding(PADDING);
        paneTop.setHgap(SPACING);
        paneTop.setVgap(SPACING);

        paneTop.add(lblId, 0, 1);
        paneTop.add(txtId, 1, 1);

        paneTop.add(lblRa, 0, 2);
        paneTop.add(txtRa, 1, 2);

        paneTop.add(lblNome, 0, 3);
        paneTop.add(txtNome, 1, 3);

        paneTop.add(lblNasc, 0, 4);
        paneTop.add(txtNasc, 1, 4);

        paneTop.add(btnAdicionar, 0, 5);
        paneTop.add(btnPesquisar, 1, 5);

        paneMain.setPadding(PADDING);
        paneMain.setTop(paneTop);
        paneMain.setBottom(tabela);

        Scene scene = new Scene(paneMain, WHIDTH, HEIGHT);
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void handle(ActionEvent e) {
        //TODO
    }

    public void generateTable() {
        tabela.getColumns().addAll(colId, colRa, colNome, colNasc);
        tabela.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabela.setItems(control.getAlunos());

        colId.setCellValueFactory(d ->
                new ReadOnlyStringWrapper(d.getValue().getId().toString())
        );
        colRa.setCellValueFactory(d ->
                new ReadOnlyStringWrapper(d.getValue().getRa())
        );
        colNome.setCellValueFactory(d ->
                new ReadOnlyStringWrapper(d.getValue().getNome())
        );
        colNasc.setCellValueFactory(item -> {
            LocalDate date = item.getValue().getNascimento();
            String text = dtf.format((date == null) ? LocalDate.EPOCH : date);
            return new ReadOnlyStringWrapper(text);
        });
    }

    public void entityToBoundary(Aluno a) {
        System.out.println(a);
        if (a == null) return;

        txtId.setText(String.valueOf(a.getId()));
        txtRa.setText(a.getRa());
        txtNome.setText(a.getNome());

        if (a.getNascimento() != null) {
            txtNasc.setText(dtf.format(a.getNascimento()));
        } else {
            txtNasc.setText(dtf.format(LocalDate.EPOCH));
        }
    }

    public Aluno boundaryToEntity() throws Exception {
        Aluno a = new Aluno();
        try {
            a.setId(Long.parseLong(txtId.getText()));
            a.setRa(txtRa.getText());
            a.setNome(txtNome.getText());
            a.setNascimento(LocalDate.parse(txtNasc.getText(), dtf));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida");
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Id inválida");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return a;
    }
}

package edu.fatec.poo;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AlunoBoundary extends Application {

    public static void main(String[] args) {
        Application.launch(AlunoBoundary.class, args);
    }

    public static double WIDTH = 720;
    public static double HEIGHT = 480;
    public static double SPACING = 10;
    public static Insets PADDING = new Insets(10);

    private AlunoControl control = new AlunoControl();

    BorderPane paneMain = new BorderPane();
    GridPane paneTop = new GridPane();

    Label lblRa = new Label("Ra:");
    TextField txtRa = new TextField();

    Label lblNome = new Label("Nome:");
    TextField txtNome = new TextField();

    Label lblNasc = new Label("Nascimento:");
    DatePicker dtpNasc = new DatePicker();

    Label lblIdade = new Label("Idade:");
    TextField txtIdade = new TextField();

    Button btnInserir = new Button("Inserir");
    Button btnAtualizar = new Button("Atualizar");

    Button btnRemover = new Button("Remover");
    Button btnPesquisar = new Button("pesquisar");

    TableView<Aluno> tabela = new TableView<>();
    TableColumn<Aluno, String> colRa = new TableColumn<>("Ra");
    TableColumn<Aluno, String> colNome = new TableColumn<>("Nome");
    TableColumn<Aluno, Integer> colIdade = new TableColumn<>("Idade");
    TableColumn<Aluno, LocalDate> colNasc = new TableColumn<>("Nascimento");

    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void start(Stage stage) throws Exception {
        generateTable();

        txtRa.textProperty().bindBidirectional(control.raProperty());
        txtNome.textProperty().bindBidirectional(control.nomeProperty());
        txtIdade.textProperty().bindBidirectional(control.idadeProperty());
        dtpNasc.valueProperty().bindBidirectional(control.nascimentoProperty());

        btnInserir.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            control.inserir();
        });
        btnAtualizar.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            control.atualizar();
        });
        btnRemover.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            control.remover();
        });
        btnPesquisar.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            control.pesquisarRa();
        });

        paneTop.setPadding(PADDING);
        paneTop.setHgap(SPACING);
        paneTop.setVgap(SPACING);

        paneTop.add(lblRa, 0, 1);
        paneTop.add(txtRa, 1, 1);

        paneTop.add(lblNome, 0, 2);
        paneTop.add(txtNome, 1, 2);

        paneTop.add(lblNasc, 0, 3);
        paneTop.add(dtpNasc, 1, 3);
        dtpNasc.setEditable(false);

        paneTop.add(lblIdade, 0, 4);
        paneTop.add(txtIdade, 1, 4);
        txtIdade.setEditable(false);
        txtIdade.setFocusTraversable(false);
        txtIdade.setMouseTransparent(false);

        paneTop.add(btnInserir, 2, 1);
        paneTop.add(btnAtualizar, 2, 2);

        paneTop.add(btnRemover, 2, 3);
        paneTop.add(btnPesquisar, 2, 4);

        paneMain.setPadding(PADDING);
        paneMain.setTop(paneTop);
        paneMain.setBottom(tabela);

        Scene scene = new Scene(paneMain, WIDTH, HEIGHT);
        stage.setScene(scene);
        stage.show();
    }

    public void generateTable() {
        tabela.getColumns().add(colRa);
        tabela.getColumns().add(colNome);
        tabela.getColumns().add(colIdade);
        tabela.getColumns().add(colNasc);

        tabela.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabela.setItems(control.getAlunos());

        colRa.setCellValueFactory(d ->
                new ReadOnlyStringWrapper(d.getValue().getRa())
        );
        colNome.setCellValueFactory(d ->
                new ReadOnlyStringWrapper(d.getValue().getNome())
        );
        colIdade.setCellValueFactory(d ->
                new ReadOnlyObjectWrapper<>(d.getValue().getIdade())
        );
        colNasc.setCellValueFactory(d ->
                new ReadOnlyObjectWrapper<>(d.getValue().getNascimento())
        );
    }
}

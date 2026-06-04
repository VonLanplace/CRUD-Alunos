package edu.fatec.poo;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AlunoControl {

    private StringProperty ra = new SimpleStringProperty();
    private StringProperty nome = new SimpleStringProperty();
    private StringProperty idade = new SimpleStringProperty();
    private ObjectProperty<LocalDate> nascimento = new SimpleObjectProperty<>();

    private UUID alunoId;

    private ObservableList<Aluno> alunos = FXCollections.observableArrayList();

    public AlunoControl() {
        createDatabase();
        createTable();
        loadAlunos();
    }

    private void loadAlunos() {
        String sql = """
                SELECT 
                    id,
                    ra,
                    nome,
                    idade,
                    nascimento
                FROM aluno;
                """;

        List<Aluno> listAlunos = new ArrayList<>();
        try (Connection c = connect();
             PreparedStatement ps = c.prepareStatement(sql);
        ) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Aluno aluno = new Aluno();
                aluno.setId(UUID.fromString(rs.getString("id")));
                aluno.setRa(rs.getString("ra"));
                aluno.setNome(rs.getString("nome"));

                Date dt = rs.getDate("nascimento");
                if (dt != null) {
                    aluno.setNascimento(dt.toLocalDate());
                } else {
                    aluno.setNascimento(null);
                }

                listAlunos.add(aluno);
            }
        } catch (Exception e) {
            showError(e);
        }
        alunos.setAll(listAlunos);
    }

    public void inserir() {
        Aluno aluno = toEntity();

        String sql = """
                INSERT INTO aluno
                    (id, ra, nome, idade, nascimento)
                VALUES
                    (?, ? ,? ,? ,?);
                """;

        try (Connection c = connect();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, aluno.getId().toString());
            ps.setString(2, aluno.getRa());
            ps.setString(3, aluno.getNome());

            if (aluno.getIdade() != null) {
                ps.setInt(4, aluno.getIdade());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            if (aluno.getNascimento() != null) {
                ps.setDate(5, Date.valueOf(aluno.getNascimento()));
            } else {
                ps.setNull(5, Types.DATE);
            }

            ps.executeUpdate();

        } catch (Exception e) {
            showError(e);
        } finally {
            loadAlunos();
        }
    }

    public void atualizar() {
        Aluno aluno = toEntity();

        String sql = """
                UPDATE aluno
                SET
                    ra = ?,
                    nome = ?,
                    idade = ?,
                    nascimento = ?
                WHERE
                    id = ?;
                """;

        try (Connection c = connect();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, aluno.getRa());
            ps.setString(2, aluno.getNome());

            if (aluno.getIdade() != null) {
                ps.setInt(3, aluno.getIdade());
            } else {
                ps.setNull(3, Types.INTEGER);
            }
            if (aluno.getNascimento() != null) {
                ps.setDate(4, Date.valueOf(aluno.getNascimento()));
            } else {
                ps.setNull(4, Types.DATE);
            }

            ps.setString(5, aluno.getId().toString());

            ps.executeUpdate();

        } catch (Exception e) {
            showError(e);
        } finally {
            loadAlunos();
        }
    }

    public void remover() {
        Aluno aluno = toEntity();
        String sql = """
                DELETE FROM aluno
                WHERE ra = ?;
                """;

        try (Connection c = connect();
             PreparedStatement ps = c.prepareStatement(sql)
        ) {
            ps.setString(1, aluno.getRa());

            ps.executeUpdate();

        } catch (Exception e) {
            showError(e);
        } finally {
            loadAlunos();
        }
    }

    public void pesquisarRa() {
        String sql = """
                SELECT 
                    id,
                    ra,
                    nome,
                    idade,
                    nascimento
                FROM aluno
                WHERE ra = ?;
                """;

        try (Connection c = connect();
             PreparedStatement ps = c.prepareStatement(sql);
        ) {
            ps.setString(1, ra.get());
            ResultSet rs = ps.executeQuery();

            Aluno aluno = new Aluno();
            if (rs.next()) {
                aluno.setId(UUID.fromString(rs.getString("id")));
                aluno.setRa(rs.getString("ra"));
                aluno.setNome(rs.getString("nome"));

                Date dt = rs.getDate("nascimento");
                if (dt != null) {
                    aluno.setNascimento(dt.toLocalDate());
                } else {
                    aluno.setNascimento(null);
                }
            }
            fromEntity(aluno);
        } catch (Exception e) {
            showError(e);
        } finally {
            loadAlunos();
        }
    }

    private void fromEntity(Aluno aluno) {
        if (aluno.getId() == null) aluno.setId(UUID.randomUUID());
        this.alunoId = aluno.getId();
        this.ra.setValue(aluno.getRa());
        this.nome.setValue(aluno.getNome());
        this.idade.setValue(String.valueOf(aluno.getIdade()));
        this.nascimento.setValue(aluno.getNascimento());
    }

    private Aluno toEntity() {
        Aluno aluno = new Aluno();
        alunoId = (alunoId == null ? UUID.randomUUID() : alunoId);
        aluno.setId(alunoId);
        aluno.setRa(ra.get() == null || ra.get().isEmpty() ? "" : ra.get());
        aluno.setNome(nome.get() == null || nome.get().isEmpty() ? "" : nome.get());
        aluno.setNascimento(nascimento.get());
        return aluno;
    }

    public void showError(Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        e.printStackTrace();

        if (e instanceof SQLException sqlEx) {
            alert.setTitle("Erro de Banco de Dados");
            if (sqlEx.getErrorCode() == 1062) {
                alert.setContentText("Erro: Este CPF ou E-mail já está cadastrado.");
            } else {
                alert.setContentText("Falha na conexão: " + sqlEx.getMessage());
            }
        } else if (e instanceof IllegalArgumentException) {
            alert.setTitle("Dados Inválidos");
            alert.setContentText(e.getMessage());
        } else {
            alert.setTitle("Erro");
            alert.setContentText("Um erro inesperado ocorreu: " + e.getMessage());
        }
        alert.showAndWait();
    }

    public Connection connect() throws ClassNotFoundException, SQLException {
        String hostname = "localhost";
        String porta = "3306";
        String dbName = "aluno";
        String user = "root";
        String senha = "12345678";

        Class.forName("org.mariadb.jdbc.Driver");

        String url = String.format(
                "jdbc:mariadb://%s:%s/%s?allowPublicKeyRetrieval=true&useSSL=false",
                hostname, porta, dbName
        );

        return DriverManager.getConnection(url, user, senha);
    }

    public void createDatabase() {
        String sql = "CREATE DATABASE IF NOT EXISTS aluno;";

        String urlServidor = "jdbc:mariadb://localhost:3306/?allowPublicKeyRetrieval=true&useSSL=false";
        String user = "root";
        String senha = "12345678";

        try {
            Class.forName("org.mariadb.jdbc.Driver");
            try (Connection c = DriverManager.getConnection(urlServidor, user, senha);
                 PreparedStatement ps = c.prepareStatement(sql)) {

                ps.executeUpdate();
            }
        } catch (Exception e) {
            showError(e);
            System.exit(0);
        }
    }

    public void createTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS aluno (
                    id VARCHAR(36) NOT NULL,
                    ra VARCHAR(5) NOT NULL UNIQUE,
                    nome VARCHAR(100) NOT NULL,
                    idade INT,
                    nascimento DATE,
                    PRIMARY KEY (id)
                );
                """;

        try (Connection c = connect();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.executeUpdate();

        } catch (Exception e) {
            showError(e);
            System.exit(0);
        }
    }

    public String getRa() {
        return ra.get();
    }

    public StringProperty raProperty() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra.set(ra);
    }

    public String getNome() {
        return nome.get();
    }

    public StringProperty nomeProperty() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome.set(nome);
    }

    public String getIdade() {
        return idade.get();
    }

    public StringProperty idadeProperty() {
        return idade;
    }

    public void setIdade(String idade) {
        this.idade.set(idade);
    }

    public LocalDate getNascimento() {
        return nascimento.get();
    }

    public ObjectProperty<LocalDate> nascimentoProperty() {
        return nascimento;
    }

    public void setNascimento(LocalDate nascimento) {
        this.nascimento.set(nascimento);
    }

    public UUID getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(UUID alunoId) {
        this.alunoId = alunoId;
    }

    public ObservableList<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(ObservableList<Aluno> alunos) {
        this.alunos = alunos;
    }
}

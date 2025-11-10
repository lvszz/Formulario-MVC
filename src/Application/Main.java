package Application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Usuario;
import model.UsuarioDAO;

public class Main extends Application {

    private TextField nomeField, emailField, enderecoField, idadeField;
    private TextArea outputArea;

    @Override
    public void start(Stage stage) {
        // --- Campos de entrada ---
        nomeField = new TextField();
        emailField = new TextField();
        enderecoField = new TextField();
        idadeField = new TextField();

        nomeField.setPromptText("Nome");
        emailField.setPromptText("Email");
        enderecoField.setPromptText("Endereço");
        idadeField.setPromptText("Idade");

        // --- Botões ---
        Button salvarBtn = new Button("Salvar");
        Button listarBtn = new Button("Listar");

        // --- Área de saída (mostrar dados) ---
        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(200);

        // --- Layout dos campos ---
        VBox formBox = new VBox(10,
                new Label("Nome:"), nomeField,
                new Label("Email:"), emailField,
                new Label("Endereço:"), enderecoField,
                new Label("Idade:"), idadeField,
                salvarBtn, listarBtn,
                new Label("Usuários cadastrados:"),
                outputArea
        );
        formBox.setPadding(new Insets(20));
        formBox.setStyle("-fx-background-color: #f2f2f2;");

        // --- Ações dos botões ---
        salvarBtn.setOnAction(e -> salvarUsuario());
        listarBtn.setOnAction(e -> listarUsuarios());

        // --- Cena e palco ---
        Scene scene = new Scene(formBox, 400, 500);
        stage.setTitle("Cadastro de Usuários");
        stage.setScene(scene);
        stage.show();
    }

    private void salvarUsuario() {
        try {
            Usuario u = new Usuario();
            u.setNome(nomeField.getText());
            u.setEmail(emailField.getText());
            u.setEndereco(enderecoField.getText());
            u.setIdade(Integer.parseInt(idadeField.getText()));

            UsuarioDAO dao = new UsuarioDAO();
            dao.inserirUsuario(u);

            outputArea.appendText("Usuário cadastrado: " + u.getNome() + "\n");

            nomeField.clear();
            emailField.clear();
            enderecoField.clear();
            idadeField.clear();

        } catch (NumberFormatException ex) {
            outputArea.appendText("Idade deve ser um número!\n");
        } catch (Exception ex) {
            outputArea.appendText("Erro ao salvar: " + ex.getMessage() + "\n");
        }
    }

    private void listarUsuarios() {
        UsuarioDAO dao = new UsuarioDAO();
        var lista = dao.listarUsuarios();

        outputArea.clear();
        for (Usuario u : lista) {
            outputArea.appendText(
                    "ID: " + u.getId() + " | Nome: " + u.getNome() +
                            " Email: " + u.getEmail() +
                            " Endereço: " + u.getEndereco() +
                            " Idade: " + u.getIdade() + "\n"
            );
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

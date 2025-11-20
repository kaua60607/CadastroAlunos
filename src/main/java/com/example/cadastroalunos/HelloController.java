package com.example.cadastroalunos;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtIdade;

    @FXML
    private ComboBox<String> cbCurso;

    @FXML
    private TableView<Aluno> tabela;

    @FXML
    private TableColumn<Aluno, String> colNome;

    @FXML
    private TableColumn<Aluno, Integer> colIdade;

    @FXML
    private TableColumn<Aluno, String> colCurso;

    private ObservableList<Aluno> listaAlunos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Cursos no ComboBox
        cbCurso.getItems().addAll("Informática", "Administração", "Enfermagem", "Direito", "Engenharia");

        // Ligação das colunas com os atributos
        colNome.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));
        colIdade.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getIdade()));
        colCurso.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCurso()));

        tabela.setItems(listaAlunos);
    }

    @FXML
    protected void adicionar() {

        try {
            String nome = txtNome.getText();
            int idade = Integer.parseInt(txtIdade.getText());
            String curso = cbCurso.getValue();

            if (nome.isEmpty() || curso == null) {
                mostrar("Preencha todos os campos.");
                return;
            }

            listaAlunos.add(new Aluno(nome, idade, curso));

            txtNome.clear();
            txtIdade.clear();
            cbCurso.setValue(null);

        } catch (NumberFormatException e) {
            mostrar("Idade inválida!");
        }
    }

    @FXML
    protected void excluir() {
        Aluno selecionado = tabela.getSelectionModel().getSelectedItem();

        if (selecionado != null) {
            listaAlunos.remove(selecionado);
        } else {
            mostrar("Selecione um aluno para excluir.");
        }
    }

    private void mostrar(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
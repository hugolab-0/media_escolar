package br.senai.sp.jandira.media_final;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.skin.LabelSkin;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.*;
import java.util.Optional;
import java.util.Scanner;

public class MediaFinal extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    Scanner sc = new Scanner(System.in);

    @Override
    public void start(Stage stage) throws Exception {
        //determine o tamanho da tela
        stage.setWidth(600);
        stage.setHeight(450);

        //determine o titulo da stage
        stage.setTitle("Media Final");

        //Painel Raiz
        BorderPane root = new BorderPane();

        Label labeTitulo = new Label();
        labeTitulo.setText("Escola \"Prof. Vicente Amato\"");

        //Formatação do texto da label
        labeTitulo.setStyle("-fx-text-FILL: #7B68EE; -fx-font-size: 20;-fx-font-weight:  bold");
        labeTitulo.setPadding(new Insets(10, 5, 60, 10));


        //painel de resultados
        VBox painelResultados = new VBox();
        Label labelAluno = new Label("Nome do aluno: ");
        Label labelMediaFinal = new Label("Media final: ");
        Label labelSituacao = new Label("Situação: ");

        painelResultados.setPadding(new Insets(30, 40, 30, 0));

        painelResultados.getChildren().addAll(labelAluno, labelMediaFinal, labelSituacao);

        //painel de botoes
        VBox painelBotoes = new VBox();
        Button botaoCalcularMedia = new Button("Calcular Media");
        Button botaoLimpar = new Button("Limpar");
        Button botaoSair = new Button("Sair");


            //painel de botoes
        painelBotoes.setPadding(new Insets(0, 40, 30, 0));
        painelBotoes.setSpacing(15);
        botaoLimpar.setPrefHeight(30);
        botaoLimpar.setPrefWidth(100);
        botaoSair.setPrefHeight(30);
        botaoSair.setPrefWidth(100);
        botaoCalcularMedia.setPrefHeight(30);
        botaoCalcularMedia.setPrefWidth(100);
       

        painelBotoes.getChildren().addAll(botaoCalcularMedia, botaoLimpar, botaoSair);

        VBox painelFormulario = new VBox();
        Label labelNome = new Label("Nome do aluno: ");
        Label labelNota1 = new Label("Nota1: ");
        Label labelNota2 = new Label("Nota2: ");
        Label labelNota3 = new Label("Nota3: ");
        Label labelNota4 = new Label("Nota4: ");
        TextField textNome = new TextField();
        TextField textNota1 = new TextField();
        TextField textNota2 = new TextField();
        TextField textNota3 = new TextField();
        TextField textnota4 = new TextField();

        painelFormulario.getChildren().addAll(
                labelNome, textNome,
                labelNota1, textNota1,
                labelNota2, textNota2,
                labelNota3, textNota3,
                labelNota4, textnota4);

        painelFormulario.setPadding(new Insets(0,0,10,20));



        root.setTop(labeTitulo);

        root.setBottom(painelResultados);

        root.setRight(painelBotoes);

        root.setLeft(painelFormulario);

        Scene scene = new Scene(root);

        stage.setScene(scene);

        //eventos no botao

        botaoCalcularMedia.setOnAction(click ->{
            String nomeDigitado = textNome.getText();
            labelAluno.setText("Nome do aluno:  " + nomeDigitado);

            //notas
            // vetor para notas
            double[] notas = new double[4];
            String[] notasStr = new String[4];

            notasStr[0] = textNota1.getText();
            notas[0] = Double.parseDouble(notasStr[0]);

            notasStr[1] = textNota2.getText();
            notas[1] = Double.parseDouble(notasStr[1]);

            notasStr[2] = textNota3.getText();
            notas[2] = Double.parseDouble(notasStr[2]);

            notasStr[3] = textnota4.getText();
            notas[3] = Double.parseDouble(notasStr[3]);

            //uso de loop while (enquanto)
            double mediaFinal = 0.0;

            //variavel para controle de voltas
            int i = 0;
            while (i < notas.length){
                mediaFinal = mediaFinal + notas[i] ;
                i= i + 1;
            }

            mediaFinal = mediaFinal / notas.length;


            String mediaFinalStr = String.format("%.1f", mediaFinal);

            labelMediaFinal.setText("Media Final:  " + mediaFinal);

            if (mediaFinal <= 4.60){
                labelSituacao.setText("Situação:  " + " Aluno reprovado");
            }
            else {
                labelSituacao.setText("Situação:  " + " Aluno aprovado");
            }

        });

        botaoLimpar.setOnAction(click ->{
            textNome.clear();
            textNota1.clear();
            textNota2.clear();
            textNota3.clear();
            textnota4.clear();

        });

        botaoSair.setOnAction( click ->{
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "fechar aplicação ?", new ButtonType("Sim"), new ButtonType("Não"));
            Optional<ButtonType> botaoPressionado = alerta.showAndWait();

            if (botaoPressionado.get() == ButtonType.YES)
            alerta.show();
           System.exit(0);
        });




        stage.show();
    }
}

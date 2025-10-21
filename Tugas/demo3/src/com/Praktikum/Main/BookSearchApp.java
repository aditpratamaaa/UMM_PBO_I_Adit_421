package com.Praktikum.Main;

import com.Praktikum.data.Book;
import com.Praktikum.data.LibraryController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class BookSearchApp extends Application {
    private final LibraryController controller = new LibraryController();
    private TextField tfNama;
    private TextField tfIdBuku;
    private TextArea resultArea;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Aplikasi Peminjaman Buku");

        // Membuat komponen UI
        Label labelTitle = new Label("FORM PEMINJAMAN BUKU");
        labelTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        labelTitle.setTextFill(Color.DARKBLUE);

        // Form input
        GridPane formGrid = new GridPane();
        formGrid.setAlignment(Pos.CENTER);
        formGrid.setHgap(10);
        formGrid.setVgap(10);
        formGrid.setPadding(new Insets(20));
        formGrid.setStyle("-fx-background-color: white; -fx-border-color: #cccccc; -fx-border-radius: 5;");

        tfNama = new TextField();
        tfNama.setPromptText("Masukkan nama peminjam");
        tfNama.setPrefWidth(250);

        tfIdBuku = new TextField();
        tfIdBuku.setPromptText("Masukkan ID buku");
        tfIdBuku.setPrefWidth(250);

        Button btnPinjam = new Button("Pinjam Buku");
        btnPinjam.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        btnPinjam.setPrefWidth(150);
        btnPinjam.setOnAction(e -> handleBorrowButton());

        // Menambahkan komponen ke grid
        formGrid.add(new Label("Nama Peminjam:"), 0, 0);
        formGrid.add(tfNama, 1, 0);
        formGrid.add(new Label("ID Buku:"), 0, 1);
        formGrid.add(tfIdBuku, 1, 1);
        formGrid.add(btnPinjam, 1, 2);
        GridPane.setHalignment(btnPinjam, javafx.geometry.HPos.RIGHT);

        // Area hasil
        resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setWrapText(true);
        resultArea.setPrefHeight(200);
        resultArea.setStyle("-fx-font-family: Arial; -fx-font-size: 14; -fx-control-inner-background: #f9f9f9;");

        // Layout utama
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(25));
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.setStyle("-fx-background-color: #f5f5f5;");
        mainLayout.getChildren().addAll(labelTitle, formGrid, resultArea);

        Scene scene = new Scene(mainLayout, 500, 500);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void handleBorrowButton() {
        String namaPeminjam = tfNama.getText().trim();
        String idBuku = tfIdBuku.getText().trim();

        if (namaPeminjam.isEmpty() || idBuku.isEmpty()) {
            showAlert("Error", "Semua field harus diisi!");
            return;
        }

        Book book = controller.searchBookById(idBuku);
        if (book != null) {
            resultArea.setText("PEMINJAMAN BERHASIL!\n\n" +
                    "Nama Peminjam: " + namaPeminjam + "\n" +
                    "Judul Buku: " + book.getNamaBuku() + "\n" +
                    "Penulis: " + book.getNamaPenulis() + "\n" +
                    "Stok Tersedia: " + book.getStokBuku());
        } else {
            resultArea.setText("Buku dengan ID " + idBuku + " tidak ditemukan.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
package com.mycompany.smartlibrary;

import com.mycompany.smartlibrary.SistemPendataanTanaman.*;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class TanamanApp extends Application {

    private Stage stage;
    private SistemTanaman sistem;

    private TextArea areaData;
    private TextField fieldCari;

    @Override
    public void start(Stage stage) {

        this.stage = stage;

        ArrayList<Tanaman> daftarTanaman = new ArrayList<>();
        HashMap<String, Anggota> dataAnggota = new HashMap<>();

        sistem = new SistemTanaman(daftarTanaman, dataAnggota);

        boolean dataTersedia = sistem.muatDataDariFile();

        if (!dataTersedia) {
            isiDataAwal();
        }

        stage.setMinWidth(800);
        stage.setMinHeight(550);

        stage.setOnCloseRequest(event -> sistem.simpanDataKeFile());

        tampilkanLogin();

        stage.show();
    }

    // DATA AWAL
    private void isiDataAwal() {

        sistem.tambahTanaman(new Bunga("Mawar", 6, 25000));
        sistem.tambahTanaman(new Bunga("Melati", 4, 15000));
        sistem.tambahTanaman(new Pohon("Mangga", 24, 75000));
        sistem.tambahTanaman(new Pohon("Jambu", 18, 50000));
        sistem.tambahTanaman(new TanamanHias("Lidah Mertua", 8, 30000));

        sistem.tambahAnggota(new Anggota("2517051001", "Melan"));
        sistem.tambahAnggota(new Anggota("2517051002", "Ajeng"));
        sistem.tambahAnggota(new Anggota("2517051016", "Nia Kurniawati"));
    }

    // SCENE 1: LOGIN
    private void tampilkanLogin() {

        Label judul = new Label("SISTEM PENDATAAN TANAMAN");
        Label subjudul = new Label("Silakan login untuk melanjutkan");

        TextField username = new TextField();
        username.setPromptText("Masukkan username");

        PasswordField password = new PasswordField();
        password.setPromptText("Masukkan password");

        Button tombolMasuk = new Button("MASUK");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(15);
        form.setAlignment(Pos.CENTER);

        form.add(new Label("Username"), 0, 0);
        form.add(username, 1, 0);

        form.add(new Label("Password"), 0, 1);
        form.add(password, 1, 1);

        form.add(tombolMasuk, 1, 2);

        VBox root = new VBox(20, judul, subjudul, form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        tombolMasuk.setOnAction(event -> {

            if (username.getText().equals("admin")
                    && password.getText().equals("admin123")) {

                tampilkanDashboard();

            } else {
                tampilkanPesan("Username atau password salah!");
            }
        });

        password.setOnAction(event -> tombolMasuk.fire());

        tombolMasuk.setOnMouseEntered(event ->
                tombolMasuk.setStyle(
                        "-fx-background-color: #a5d6a7;"));

        tombolMasuk.setOnMouseExited(event ->
                tombolMasuk.setStyle(""));

        Scene sceneLogin = new Scene(root, 800, 550);

        stage.setTitle("Login - Sistem Pendataan Tanaman");
        stage.setResizable(false);
        stage.setScene(sceneLogin);
        stage.centerOnScreen();
    }

    // SCENE 2: DASHBOARD
    private void tampilkanDashboard() {
    try {
        java.nio.file.Path path = java.nio.file.Paths.get(
            "src/main/resources/com/mycompany/smartlibrary/DashboardView.fxml"
        );

        if (!java.nio.file.Files.exists(path)) {
            throw new Exception("File DashboardView.fxml tidak ditemukan di: "
                    + path.toAbsolutePath());
        }

        FXMLLoader loader = new FXMLLoader(path.toUri().toURL());
        Parent root = loader.load();

        DashboardController controller = loader.getController();
        controller.setSistem(sistem);

        Scene scene = new Scene(root, 1000, 700);
        stage.setTitle("Dashboard - Sistem Pendataan Tanaman");
        stage.setResizable(true);
        stage.setScene(scene);
        stage.centerOnScreen();
    } catch (Exception e) {
        e.printStackTrace();
        tampilkanPesan("Gagal membuka Dashboard: " + e.getMessage());
    }
}
    // PESAN INFORMASI
    private void tampilkanPesan(String pesan) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

    public static void main(String[] args) {

        launch(args);
    }
}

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

        Label judul = new Label("Dashboard Pendataan Tanaman");
        Label status = new Label("Sistem Pendataan Tanaman Aktif");

        Button tombolTanaman = new Button("Data Tanaman");
        Button tombolAnggota = new Button("Data Anggota");
        Button tombolTambah = new Button("Tambah Tanaman");
        Button tombolLog = new Button("Log Transaksi");
        Button tombolSimpan = new Button("Simpan Data");
        Button tombolLogout = new Button("Logout");

        // SIDEBAR: VBOX
        VBox sidebar = new VBox(12,
                tombolTanaman,
                tombolAnggota,
                tombolTambah,
                tombolLog,
                tombolSimpan,
                tombolLogout
        );

        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(170);

        // PENCARIAN
        fieldCari = new TextField();
        fieldCari.setPromptText("Cari nama tanaman...");

        HBox bagianAtas = new HBox(15, judul, fieldCari);
        bagianAtas.setAlignment(Pos.CENTER_LEFT);
        bagianAtas.setPadding(new Insets(15));

        // TAMPILAN DATA
        areaData = new TextArea();
        areaData.setEditable(false);
        areaData.setWrapText(true);

        // FORM TAMBAH TANAMAN: GRIDPANE
        GridPane formTambah = new GridPane();

        formTambah.setHgap(10);
        formTambah.setVgap(10);
        formTambah.setPadding(new Insets(15));

        TextField inputNama = new TextField();
        inputNama.setPromptText("Nama tanaman");

        TextField inputUmur = new TextField();
        inputUmur.setPromptText("Umur dalam bulan");

        TextField inputHarga = new TextField();
        inputHarga.setPromptText("Harga tanaman");

        ComboBox<String> pilihanJenis = new ComboBox<>();

        pilihanJenis.getItems().addAll(
                "Bunga",
                "Pohon",
                "Tanaman Hias"
        );

        pilihanJenis.setPromptText("Pilih jenis");

        Button simpanTanaman = new Button("Tambahkan");

        formTambah.add(new Label("Nama"), 0, 0);
        formTambah.add(inputNama, 1, 0);

        formTambah.add(new Label("Umur"), 0, 1);
        formTambah.add(inputUmur, 1, 1);

        formTambah.add(new Label("Harga"), 0, 2);
        formTambah.add(inputHarga, 1, 2);

        formTambah.add(new Label("Jenis"), 0, 3);
        formTambah.add(pilihanJenis, 1, 3);

        formTambah.add(simpanTanaman, 1, 4);

        // KERANGKA DASHBOARD: BORDERPANE
        BorderPane root = new BorderPane();

        root.setTop(bagianAtas);
        root.setLeft(sidebar);
        root.setCenter(areaData);

        HBox bagianBawah = new HBox(status);
        bagianBawah.setPadding(new Insets(12));

        root.setBottom(bagianBawah);

        // TOMBOL DATA TANAMAN
        tombolTanaman.setOnAction(event -> {

            root.setCenter(areaData);

            areaData.setText(
                    sistem.getDaftarTanamanTeks());
        });

        // TOMBOL DATA ANGGOTA
        tombolAnggota.setOnAction(event -> {

            root.setCenter(areaData);

            areaData.setText(
                    sistem.getDaftarAnggotaTeks());
        });

        // TOMBOL FORM TAMBAH TANAMAN
        tombolTambah.setOnAction(event -> {

            VBox kontenTambah = new VBox(
                    10,
                    new Label("FORM TAMBAH TANAMAN"),
                    formTambah,
                    areaData
            );

            kontenTambah.setPadding(new Insets(10));

            root.setCenter(kontenTambah);
        });

        // SIMPAN TANAMAN BARU
        simpanTanaman.setOnAction(event -> {

            try {

                String nama = inputNama.getText().trim();

                int umur = Integer.parseInt(
                        inputUmur.getText());

                double harga = Double.parseDouble(
                        inputHarga.getText());

                String jenis = pilihanJenis.getValue();

                if (nama.isEmpty() || jenis == null
                        || umur < 0 || harga < 0) {

                    tampilkanPesan(
                            "Lengkapi data dengan benar!");

                    return;
                }

                Tanaman tanamanBaru;

                switch (jenis) {

                    case "Bunga":
                        tanamanBaru =
                                new Bunga(nama, umur, harga);
                        break;

                    case "Pohon":
                        tanamanBaru =
                                new Pohon(nama, umur, harga);
                        break;

                    default:
                        tanamanBaru =
                                new TanamanHias(nama, umur, harga);
                        break;
                }

                sistem.tambahTanaman(tanamanBaru);

                areaData.setText(
                        sistem.getDaftarTanamanTeks());

                inputNama.clear();
                inputUmur.clear();
                inputHarga.clear();
                pilihanJenis.setValue(null);

                tampilkanPesan(
                        "Data tanaman berhasil ditambahkan!");

            } catch (NumberFormatException e) {

                tampilkanPesan(
                        "Umur dan harga harus berupa angka!");
            }
        });

        // TOMBOL LOG TRANSAKSI
        tombolLog.setOnAction(event -> {

            try {

                Path file = Path.of("log_transaksi.txt");

                if (Files.exists(file)) {

                    areaData.setText(
                            Files.readString(file));

                } else {

                    areaData.setText(
                            "Belum ada riwayat transaksi.");
                }

                root.setCenter(areaData);

            } catch (Exception e) {

                tampilkanPesan(
                        "Gagal membaca log transaksi.");
            }
        });

        // TOMBOL SIMPAN DATA
        tombolSimpan.setOnAction(event -> {

            sistem.simpanDataKeFile();

            tampilkanPesan(
                    "Data berhasil disimpan!");
        });

        // LOGOUT
        tombolLogout.setOnAction(event -> {

            tampilkanLogin();
        });

        // LIVE SEARCH: KEY EVENT
        fieldCari.setOnKeyReleased(event -> {

            String kataKunci =
                    fieldCari.getText().toLowerCase();

            String semuaData =
                    sistem.getDaftarTanamanTeks();

            if (kataKunci.isEmpty()) {

                areaData.setText(semuaData);

            } else {

                StringBuilder hasil = new StringBuilder();

                String[] bagian =
                        semuaData.split("-{5,}");

                for (String data : bagian) {

                    if (data.toLowerCase().contains(kataKunci)) {

                        hasil.append(data);
                        hasil.append(
                                "\n-------------------------\n");
                    }
                }

                if (hasil.length() == 0) {

                    areaData.setText(
                            "Tanaman tidak ditemukan.");

                } else {

                    areaData.setText(hasil.toString());
                }
            }

            root.setCenter(areaData);
        });

        // SHORTCUT ESCAPE: KEY EVENT
        areaData.setOnKeyPressed(event -> {

            if (event.getCode() == KeyCode.ESCAPE) {

                fieldCari.clear();

                areaData.setText(
                        sistem.getDaftarTanamanTeks());
            }
        });

        // DOUBLE CLICK: MOUSE EVENT
        areaData.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {

                areaData.setStyle(
                        "-fx-control-inner-background: #f1f8e9;");
            }
        });

        areaData.setText(
                sistem.getDaftarTanamanTeks());

        Scene sceneDashboard =
                new Scene(root, 1000, 650);

        stage.setTitle("Dashboard - Sistem Pendataan Tanaman");
        stage.setResizable(true);
        stage.setScene(sceneDashboard);
        stage.centerOnScreen();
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

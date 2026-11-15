package com.mycompany.smartlibrary.SistemPendataanTanaman;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class SistemTanaman {

    private ArrayList<Tanaman> daftarTanaman;
    private HashMap<String, Anggota> dataAnggota;
    private RumahTanaman rumahTanaman;

    public SistemTanaman(
            ArrayList<Tanaman> daftarTanaman,
            HashMap<String, Anggota> dataAnggota) {

        this.daftarTanaman = daftarTanaman;
        this.dataAnggota = dataAnggota;

        // Composition
        this.rumahTanaman = new RumahTanaman();
    }

    public void tambahTanaman(Tanaman tanaman) {
        daftarTanaman.add(tanaman);
        System.out.println("Tanaman berhasil ditambahkan.");
    }

    public void tampilkanTanaman() {
        System.out.println("\n--- DATA TANAMAN ---");

        if (daftarTanaman.isEmpty()) {
            System.out.println("Belum ada data tanaman.");
            return;
        }

        for (int i = 0; i < daftarTanaman.size(); i++) {
            System.out.println("\nTanaman ke-" + (i + 1));
            daftarTanaman.get(i).tampilkanInfo();
        }
    }

    public Tanaman cariTanaman(String nama) {
        for (Tanaman tanaman : daftarTanaman) {
            if (tanaman.getNama().equalsIgnoreCase(nama)) {
                return tanaman;
            }
        }

        return null;
    }

    public void tambahAnggota(Anggota anggota) {
        dataAnggota.put(anggota.getNpm(), anggota);
        System.out.println("Anggota berhasil ditambahkan.");
    }

    public Anggota cariAnggota(String npm) {
        return dataAnggota.get(npm);
    }

    public void tampilkanAnggota() {
        System.out.println("\n--- DATA ANGGOTA ---");

        if (dataAnggota.isEmpty()) {
            System.out.println("Belum ada data anggota.");
            return;
        }

        for (Anggota anggota : dataAnggota.values()) {
            System.out.println();
            anggota.tampilkanInfo();
        }
    }

    public HashMap<String, Anggota> getDataAnggota() {
        return dataAnggota;
    }

    public void tampilkanRumahTanaman() {
        System.out.println("\n--- INFORMASI COMPOSITION ---");
        rumahTanaman.tampilkanInfo();
    }

    // File I/O dan Serialization
    public void simpanDataKeFile() {
        try (FileOutputStream file =
                     new FileOutputStream("data_tanaman.dat");
             ObjectOutputStream output =
                     new ObjectOutputStream(file)) {

            output.writeObject(daftarTanaman);
            output.writeObject(dataAnggota);

            System.out.println(
                    "Data tanaman dan anggota berhasil disimpan.");

        } catch (IOException e) {
            System.out.println(
                    "Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Deserialization
    @SuppressWarnings("unchecked")
    public boolean muatDataDariFile() {

        File file = new File("data_tanaman.dat");

        if (!file.exists()) {
            return false;
        }

        try (FileInputStream inputFile =
                     new FileInputStream(file);
             ObjectInputStream input =
                     new ObjectInputStream(inputFile)) {

            ArrayList<Tanaman> tanamanTersimpan =
                    (ArrayList<Tanaman>) input.readObject();

            HashMap<String, Anggota> anggotaTersimpan =
                    (HashMap<String, Anggota>) input.readObject();

            daftarTanaman.clear();
            daftarTanaman.addAll(tanamanTersimpan);

            dataAnggota.clear();
            dataAnggota.putAll(anggotaTersimpan);

            // Memperbarui penghitung setelah data dimuat.
            Tanaman.aturTotalTanaman(daftarTanaman.size());

            System.out.println(
                    "Data berhasil dimuat dari data_tanaman.dat.");

            return true;

        } catch (IOException | ClassNotFoundException
                | ClassCastException e) {

            System.out.println(
                    "Gagal memuat data: " + e.getMessage());

            return false;
        }
    }

    // Membaca log transaksi
    public void bacaLogTransaksi() {

        File file = new File("log_transaksi.txt");

        System.out.println("\n--- RIWAYAT TRANSAKSI ---");

        if (!file.exists()) {
            System.out.println("Belum ada file riwayat transaksi.");
            return;
        }

        try (Scanner pembaca = new Scanner(file)) {

            if (!pembaca.hasNextLine()) {
                System.out.println("Riwayat transaksi masih kosong.");
                return;
            }

            while (pembaca.hasNextLine()) {
                System.out.println(pembaca.nextLine());
            }

        } catch (IOException e) {
            System.out.println(
                    "Gagal membaca log: " + e.getMessage());
        }
    }
}
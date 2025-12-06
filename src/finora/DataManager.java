/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finora;

import java.io.*;
import java.util.ArrayList;

public class DataManager {

    private ArrayList<Kategori> listKategori = new ArrayList<>();
    private final String FILE_NAME = "data_kategori.txt";

    public DataManager() {
        loadFromFile();
    }

    // Load data
    public void loadFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("File tidak ditemukan. Membuat data baru...");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|"); // format: nama|saldo
                if (data.length == 2) {
                    String nama = data[0];
                    int saldo = Integer.parseInt(data[1]);
                    listKategori.add(new Kategori(nama, saldo));
                }
            }

            System.out.println("Data berhasil dimuat!");

        } catch (Exception e) {
            System.out.println("Gagal membaca file!");
        }
    }

    // save data
    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Kategori k : listKategori) {
                bw.write(k.getNama() + "|" + k.getSaldo());
                bw.newLine();
            }

            System.out.println("Data berhasil disimpan!");

        } catch (Exception e) {
            System.out.println("Gagal menyimpan file!");
        }
    }

    
    // logika program
    public void tambahKategori(String nama) {
        listKategori.add(new Kategori(nama, 0));
        System.out.println("Kategori berhasil ditambahkan!");
    }

    public Kategori cariKategori(String nama) {
        for (Kategori k : listKategori) {
            if (k.getNama().equalsIgnoreCase(nama)) {
                return k;
            }
        }
        return null;
    }

    public void tampilkanKategori() {
        System.out.println("\n=== DAFTAR KATEGORI ===");
        if (listKategori.isEmpty()) {
            System.out.println("Belum ada kategori!");
        } else {
            for (Kategori k : listKategori) {
                System.out.println("- " + k.getNama() + " | Saldo: " + k.getSaldo());
            }
        }
        System.out.println();
    }
}

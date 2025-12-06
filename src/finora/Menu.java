/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finora;

import java.util.Scanner;

public class Menu {

    private Scanner input = new Scanner(System.in);
    private DataManager dataManager;

    public Menu(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    public void mainMenu() {
        boolean ulangTransaksi = true;

        while (ulangTransaksi) {

            System.out.println("====== MENU UTAMA ======");
            System.out.println("1. Tambah Kategori");
            System.out.println("2. Tambah Saldo");
            System.out.println("3. Kurangi Saldo");
            System.out.println("4. Lihat Semua Kategori");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            
            int pilihan = input.nextInt();
            input.nextLine(); // menghindari masalah newline

            switch (pilihan) {
                case 1 -> menuTambahKategori();
                case 2 -> menuTambahSaldo();
                case 3 -> menuKurangiSaldo();
                case 4 -> dataManager.tampilkanKategori();
                case 0 -> {
                    simpanDataSebelumKeluar();
                    return;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }
            System.out.print("Ingin melakukan aktivitas lain? (y/n): ");
            String jawab = input.nextLine();

            if (!jawab.equalsIgnoreCase("y")) {
                simpanDataSebelumKeluar();
                return;
            }
        }
    }

    private void menuTambahKategori() {
        System.out.print("Masukkan nama kategori: ");
        String nama = input.nextLine();
        dataManager.tambahKategori(nama);
    }

    private void menuTambahSaldo() {
        System.out.print("Nama kategori: ");
        String nama = input.nextLine();
        Kategori k = dataManager.cariKategori(nama);

        if (k == null) {
            System.out.println("Kategori tidak ditemukan!");
            return;
        }

        System.out.print("Jumlah penambahan saldo: ");
        int jumlah = input.nextInt();
        input.nextLine();

        k.tambahSaldo(jumlah);
        System.out.println("Saldo berhasil ditambah!");
    }

    private void menuKurangiSaldo() {
        System.out.print("Nama kategori: ");
        String nama = input.nextLine();
        Kategori k = dataManager.cariKategori(nama);

        if (k == null) {
            System.out.println("Kategori tidak ditemukan!");
            return;
        }

        System.out.print("Jumlah pengurangan saldo: ");
        int jumlah = input.nextInt();
        input.nextLine();

        if (k.kurangiSaldo(jumlah)) {
            System.out.println("Saldo berhasil dikurangi!");
        } else {
            System.out.println("Saldo tidak cukup!");
        }
    }

    private void simpanDataSebelumKeluar() {
        System.out.print("Simpan data sebelum keluar? (y/n): ");
        String simpan = input.nextLine();

        if (simpan.equalsIgnoreCase("y")) {
            dataManager.saveToFile();
        }

        System.out.println("Program selesai.");
    }
}

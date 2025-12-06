/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finora;

public class Kategori {

    private String nama;
    private int saldo;

    public Kategori(String nama, int saldo) {
        this.nama = nama;
        this.saldo = saldo;
    }

    public String getNama() {
        return nama;
    }

    public int getSaldo() {
        return saldo;
    }

    public void tambahSaldo(int jumlah) {
        this.saldo += jumlah;
    }

    public boolean kurangiSaldo(int jumlah) {
        if (jumlah > saldo) {
            return false;
        }
        this.saldo -= jumlah;
        return true;
    }

    @Override
    public String toString() {
        return nama + " | " + saldo;
    }
}


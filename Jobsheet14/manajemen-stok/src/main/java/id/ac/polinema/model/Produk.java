/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.model;

public class Produk {
    private String namaProduk;
    private int stokAktual;

    public Produk(String namaProduk, int stokAktual) {
        this.namaProduk = namaProduk;
        this.stokAktual = stokAktual;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getStokAktual() {
        return stokAktual;
    }

    public void setStokAktual(int stokAktual) {
        this.stokAktual = stokAktual;
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.model;

public class MutasiStok {

    private String id;
    private String namaProduk;
    private String jenisAktivitas;
    private int jumlah;
    private String keterangan;
    private String status;

    public MutasiStok(String id, String namaProduk, String jenisAktivitas, int jumlah, String keterangan) {
        this.id = id;
        this.namaProduk = namaProduk;
        this.jenisAktivitas = jenisAktivitas;
        this.jumlah = jumlah;
        this.keterangan = keterangan;
        this.status = "AKTIF";
    }

    public String getId() {
        return id;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public String getJenisAktivitas() {
        return jenisAktivitas;
    }

    public int getJumlah() {
        return jumlah;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public String getStatus() {
        return status;
    }

    public void batalkan() {
        this.status = "DIBATALKAN";
    }
}

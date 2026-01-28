/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayamgeprek.obj;

/**
 *
 * @author ACER
 */

public class Menu {
    
    // Perbaikan: Mengganti nama field agar sinkron dengan tabel 'menu'
    // Perhatikan: Menghapus field lama seperti 'stok', 'gambar_produk', 'id_supplier'

    private int id_menu;          // <-- Sebelumnya id_produk
    private String nama_menu;     // <-- Sebelumnya nama_produk
    private double harga;         // Tetap ada
    private int id_kategori;      // Ditambahkan, sesuai tabel menu
    private String deskripsi;     // Ditambahkan, sesuai tabel menu

    // 1. GETTER dan SETTER untuk id_menu (Menggantikan id_produk)
    
    // Metode setId_menu() yang dibutuhkan oleh ManageMenu.java
    public void setId_menu(int id_menu) { 
        this.id_menu = id_menu;
    }
    
    public int getId_menu() {
        return id_menu;
    }

    // 2. GETTER dan SETTER untuk nama_menu (Menggantikan nama_produk)

    // Metode setnama_menu() yang dibutuhkan oleh ManageMenu.java
    // (Walaupun penamaan yang baik adalah setNamaMenu, kita ikuti error di ManageMenu)
    public void setnama_menu(String nama_menu) { 
        this.nama_menu = nama_menu;
    }

    public String getNama_menu() {
        return nama_menu;
    }

    // 3. GETTER dan SETTER untuk Harga (Harga)
    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    // 4. GETTER dan SETTER untuk id_kategori
    // Anda mungkin perlu ini untuk menyimpan data yang diklik dari tabel
    public int getId_kategori() {
        return id_kategori;
    }

    public void setId_kategori(int id_kategori) {
        this.id_kategori = id_kategori;
    }

    // 5. GETTER dan SETTER untuk deskripsi
    
    // Metode setDeskripsi() yang dibutuhkan oleh ManageMenu.java
    public void setDeskripsi(String deskripsi) { 
        this.deskripsi = deskripsi;
    }

    public String getDeskripsi() {
        return deskripsi;
    }
    
}
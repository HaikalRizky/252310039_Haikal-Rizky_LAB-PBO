package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.JOptionPane;

public class AppBukuTelp {

    public static void main(String[] args) {
        // Menggunakan ArrayList multidimensi (ArrayList di dalam ArrayList)
        ArrayList<ArrayList<String>> bukuTelepon = new ArrayList<>();

        // Memasukkan 3 data awal sesuai tabel pada modul (menggunakan ArrayList 1 dimensi per baris)
        bukuTelepon.add(new ArrayList<>(Arrays.asList(
            "Septian Cahyadi", "Dramaga cantik residence II, Bogor", "+62 899-9506-210"
        )));
        bukuTelepon.add(new ArrayList<>(Arrays.asList(
            "Iman Mulia", "Jl.Manunggal, Bogor", "+62 819-3208-0875"
        )));
        bukuTelepon.add(new ArrayList<>(Arrays.asList(
            "Edi Nurachmad", "Taman Cimanggu Permai, Bogor", "+62 856-9389-0384"
        )));

        // Form isian data baru menggunakan JOptionPane
        int pilihan = JOptionPane.showConfirmDialog(
            null,
            "Apakah Anda ingin menambahkan data buku telepon baru?",
            "Form Buku Telepon",
            JOptionPane.YES_NO_OPTION
        );

        while (pilihan == JOptionPane.YES_OPTION) {
            String nama = JOptionPane.showInputDialog(null, "Masukkan Nama Lengkap:", "Input Data", JOptionPane.QUESTION_MESSAGE);
            if (nama == null) break; // Berhenti jika user menekan Cancel

            String alamat = JOptionPane.showInputDialog(null, "Masukkan Alamat:", "Input Data", JOptionPane.QUESTION_MESSAGE);
            if (alamat == null) break;

            String noTelp = JOptionPane.showInputDialog(null, "Masukkan No Telp:", "Input Data", JOptionPane.QUESTION_MESSAGE);
            if (noTelp == null) break;

            // Simpan input baru ke dalam ArrayList 1 dimensi, lalu masukkan ke ArrayList multidimensi
            ArrayList<String> barisBaru = new ArrayList<>();
            barisBaru.add(nama);
            barisBaru.add(alamat);
            barisBaru.add(noTelp);
            bukuTelepon.add(barisBaru);

            pilihan = JOptionPane.showConfirmDialog(
                null,
                "Data berhasil ditambahkan!\nIngin menambah data lagi?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
            );
        }

        // Menyusun output seluruh data buku telepon untuk ditampilkan di JOptionPane
        StringBuilder output = new StringBuilder("=== DAFTAR BUKU TELEPON ===\n\n");
        for (int i = 0; i < bukuTelepon.size(); i++) {
            ArrayList<String> kontak = bukuTelepon.get(i);
            output.append((i + 1)).append(". Nama Lengkap : ").append(kontak.get(0)).append("\n")
                  .append("   Alamat       : ").append(kontak.get(1)).append("\n")
                  .append("   No Telp      : ").append(kontak.get(2)).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, output.toString(), "Data Buku Telepon", JOptionPane.INFORMATION_MESSAGE);
    }
}
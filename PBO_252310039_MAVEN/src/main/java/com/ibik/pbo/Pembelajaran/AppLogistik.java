package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppLogistik {

    public static void main(String[] args) {
        ArrayList<String> daftarPengiriman = new ArrayList<>();
        int nomorUrutResi = 1;

        while (true) {
            String[] menu = {"Input Pesanan", "Tracking Pesanan", "Keluar"};
            int pilihanMenu = JOptionPane.showOptionDialog(
                null,
                "Sistem Logistik PT. XYZ\nSilakan pilih menu:",
                "PT. XYZ Logistik",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                menu,
                menu[0]
            );

            // Jika menekan tombol X (Close) atau memilih menu Keluar
            if (pilihanMenu == 2 || pilihanMenu == JOptionPane.CLOSED_OPTION) {
                if (konfirmasiKeluar()) {
                    break; // Program selesai
                } else {
                    continue; // Kembali ke program utama
                }
            }

            if (pilihanMenu == 0) {
                // === MENU 1: INPUT PESANAN ===
                String tujuan = inputTeksDenganValidasi("Masukkan Kota/Lokasi Tujuan Ekspedisi:");
                if (tujuan == null) continue; // Kembali ke program utama jika pilih NO saat Cancel

                Double beratGram = inputAngkaDenganValidasi("Masukkan Berat Barang (dalam gram):");
                if (beratGram == null) continue;

                Double jarakKm = inputAngkaDenganValidasi("Masukkan Jarak Tempuh (dalam km):");
                if (jarakKm == null) continue;

                // Perhitungan tarif
                int kelipatanBerat = (int) Math.ceil(beratGram / 100.0);
                if (kelipatanBerat < 1) kelipatanBerat = 1;
                double biayaBerat = kelipatanBerat * 5000;

                int kelipatanJarak = (int) Math.ceil(jarakKm / 10.0);
                if (kelipatanJarak < 1) kelipatanJarak = 1;
                double biayaJarak = kelipatanJarak * 8000;

                double totalBiaya = biayaBerat + biayaJarak;

                // Generate Nomor Resi
                String noResi = String.format("XYZ-%04d", nomorUrutResi++);
                String status = "Paket sedang diproses & siap dikirim menuju " + tujuan;

                // Simpan ke ArrayList
                String record = noResi + "|" + tujuan + "|" + beratGram + "|" + jarakKm + "|" + (long) totalBiaya + "|" + status;
                daftarPengiriman.add(record);

                String struk = "=== PESANAN BERHASIL DIBUAT ===\n"
                             + "No. Resi     : " + noResi + "\n"
                             + "Tujuan       : " + tujuan + "\n"
                             + "Berat        : " + beratGram + " gr (Rp " + String.format("%,d", (long) biayaBerat) + ")\n"
                             + "Jarak        : " + jarakKm + " km (Rp " + String.format("%,d", (long) biayaJarak) + ")\n"
                             + "Total Biaya  : Rp " + String.format("%,d", (long) totalBiaya) + "\n"
                             + "Status       : " + status;

                JOptionPane.showMessageDialog(null, struk, "Resi Pengiriman", JOptionPane.INFORMATION_MESSAGE);

            } else if (pilihanMenu == 1) {
                // === MENU 2: TRACKING PESANAN ===
                // Validasi 4c: Jika belum melakukan Input Pesanan, tidak bisa mengakses tracking pesanan
                if (daftarPengiriman.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        null,
                        "Anda belum melakukan Input Pesanan!\nSilakan lakukan Input Pesanan terlebih dahulu.",
                        "Error Info",
                        JOptionPane.ERROR_MESSAGE
                    );
                    continue;
                }

                String cariResi = inputTeksDenganValidasi("Masukkan Nomor Resi yang ingin dilacak (contoh: XYZ-0001):");
                if (cariResi == null) continue;

                boolean ditemukan = false;
                for (String data : daftarPengiriman) {
                    String[] bagian = data.split("\\|");
                    if (bagian[0].equalsIgnoreCase(cariResi.trim())) {
                        String infoLacak = "=== HASIL TRACKING PESANAN ===\n"
                                         + "No. Resi      : " + bagian[0] + "\n"
                                         + "Tujuan        : " + bagian[1] + "\n"
                                         + "Berat / Jarak : " + bagian[2] + " gr / " + bagian[3] + " km\n"
                                         + "Total Biaya   : Rp " + String.format("%,d", Long.parseLong(bagian[4])) + "\n"
                                         + "Status        : " + bagian[5];
                        JOptionPane.showMessageDialog(null, infoLacak, "Status Pengiriman", JOptionPane.INFORMATION_MESSAGE);
                        ditemukan = true;
                        break;
                    }
                }

                // Validasi 4d: Jika nomor resi tidak ditemukan menampilkan dialog Error Info "Data tidak ditemukan"
                if (!ditemukan) {
                    JOptionPane.showMessageDialog(
                        null,
                        "Data tidak ditemukan",
                        "Error Info",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }
    }

    // Validasi Input Teks + Tombol CANCEL (Soal 4b)
    private static String inputTeksDenganValidasi(String pesan) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, pesan, "Input Data", JOptionPane.QUESTION_MESSAGE);
            if (input == null) { // User menekan tombol CANCEL
                if (konfirmasiKeluar()) {
                    System.exit(0); // Jika YA, program selesai
                } else {
                    return null; // Jika NO, kembali ke program utama
                }
            }
            if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Input tidak boleh kosong!", "Error Info", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            return input.trim();
        }
    }

    // Validasi Input Angka (Soal 4a) + Tombol CANCEL (Soal 4b)
    private static Double inputAngkaDenganValidasi(String pesan) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, pesan, "Input Angka", JOptionPane.QUESTION_MESSAGE);
            if (input == null) { // User menekan tombol CANCEL
                if (konfirmasiKeluar()) {
                    System.exit(0); // Jika YA, program selesai
                } else {
                    return null; // Jika NO, kembali ke program utama
                }
            }
            try {
                double angka = Double.parseDouble(input.trim());
                if (angka <= 0) {
                    JOptionPane.showMessageDialog(null, "Angka harus lebih dari 0!", "Error Info", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                return angka;
            } catch (NumberFormatException e) {
                // Validasi 4a: Jika inputan bukan angka menampilkan dialog Error Info "Masukan angka"
                JOptionPane.showMessageDialog(null, "Masukan angka", "Error Info", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Dialog Konfirmasi Keluar (Soal 4b)
    private static boolean konfirmasiKeluar() {
        int jawab = JOptionPane.showConfirmDialog(
            null,
            "Apakah anda ingin keluar?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        return jawab == JOptionPane.YES_OPTION;
    }
}
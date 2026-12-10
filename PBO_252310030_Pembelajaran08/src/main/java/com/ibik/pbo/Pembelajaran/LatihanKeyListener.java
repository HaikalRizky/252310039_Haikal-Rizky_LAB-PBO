package com.ibik.pbo.Pembelajaran;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class LatihanKeyListener extends JFrame implements KeyListener {

    private CanvasPanel canvas;
    private int posX = 220;
    private int posY = 60;
    private final int UKURAN_OBJEK = 50;
    private final int KECEPATAN = 15;

    // 0 = Hadap Kiri, 1 = Hadap Kanan, 2 = Hadap Atas, 3 = Hadap Bawah
    private int arahObjek = 0;

    public LatihanKeyListener() {
        setTitle("Contoh Key Listener");
        setSize(520, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        canvas = new CanvasPanel();
        canvas.setBackground(Color.BLUE);
        add(canvas);

        // Daftarkan KeyListener ke JFrame dan pastikan bisa menerima fokus keyboard
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        int batasKanan = canvas.getWidth() - UKURAN_OBJEK;
        int batasBawah = canvas.getHeight() - UKURAN_OBJEK;

        // 1. Tombol [A] atau Panah Kiri (<-)
        if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
            posX -= KECEPATAN;
            arahObjek = 0; // Hadap kiri

            // Jika menyentuh ujung kiri frame -> pantulkan & ganti objek hadap kanan
            if (posX <= 0) {
                posX = 0;
                arahObjek = 1;
            }
        }
        // 2. Tombol [D] atau Panah Kanan (->)
        else if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
            posX += KECEPATAN;
            arahObjek = 1; // Hadap kanan

            // Jika menyentuh ujung kanan frame -> pantulkan & ganti objek hadap kiri
            if (posX >= batasKanan) {
                posX = batasKanan;
                arahObjek = 0;
            }
        }
        // 3. Tombol [W] atau Panah Atas (↑)
        else if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
            posY -= KECEPATAN;
            arahObjek = 2; // Hadap atas

            // Jika menyentuh ujung atas frame -> ganti objek hadap bawah
            if (posY <= 0) {
                posY = 0;
                arahObjek = 3;
            }
        }
        // 4. Tombol [S] atau Panah Bawah (↓)
        else if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
            posY += KECEPATAN;
            arahObjek = 3; // Hadap bawah

            // Jika menyentuh ujung bawah frame -> ganti objek hadap atas
            if (posY >= batasBawah) {
                posY = batasBawah;
                arahObjek = 2;
            }
        }

        // Gambar ulang posisi & bentuk objek terbaru
        canvas.repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}

    // Panel khusus untuk menggambar objek pesawat/roket sesuai arah
    private class CanvasPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int cx = posX + UKURAN_OBJEK / 2;
            int cy = posY + UKURAN_OBJEK / 2;

            // Gambar sayap / ekor merah
            g2.setColor(Color.RED);
            Polygon sayap = new Polygon();
            if (arahObjek == 0) { // Hadap Kiri (ekor di kanan)
                sayap.addPoint(posX + 35, posY + 5);
                sayap.addPoint(posX + 48, posY + 25);
                sayap.addPoint(posX + 35, posY + 45);
            } else if (arahObjek == 1) { // Hadap Kanan (ekor di kiri)
                sayap.addPoint(posX + 15, posY + 5);
                sayap.addPoint(posX + 2, posY + 25);
                sayap.addPoint(posX + 15, posY + 45);
            } else if (arahObjek == 2) { // Hadap Atas (ekor di bawah)
                sayap.addPoint(posX + 5, posY + 35);
                sayap.addPoint(posX + 25, posY + 48);
                sayap.addPoint(posX + 45, posY + 35);
            } else { // Hadap Bawah (ekor di atas)
                sayap.addPoint(posX + 5, posY + 15);
                sayap.addPoint(posX + 25, posY + 2);
                sayap.addPoint(posX + 45, posY + 15);
            }
            g2.fillPolygon(sayap);

            // Gambar badan utama objek (putih)
            g2.setColor(Color.WHITE);
            if (arahObjek == 0 || arahObjek == 1) {
                g2.fillOval(posX + 8, posY + 12, 34, 26);
            } else {
                g2.fillOval(posX + 12, posY + 8, 26, 34);
            }

            // Gambar indikator arah moncong (hitam)
            g2.setColor(Color.BLACK);
            Polygon moncong = new Polygon();
            if (arahObjek == 0) { // Panah kiri
                moncong.addPoint(posX + 12, cy);
                moncong.addPoint(posX + 22, cy - 6);
                moncong.addPoint(posX + 22, cy + 6);
            } else if (arahObjek == 1) { // Panah kanan
                moncong.addPoint(posX + 38, cy);
                moncong.addPoint(posX + 28, cy - 6);
                moncong.addPoint(posX + 28, cy + 6);
            } else if (arahObjek == 2) { // Panah atas
                moncong.addPoint(cx, posY + 12);
                moncong.addPoint(cx - 6, posY + 22);
                moncong.addPoint(cx + 6, posY + 22);
            } else { // Panah bawah
                moncong.addPoint(cx, posY + 38);
                moncong.addPoint(cx - 6, posY + 28);
                moncong.addPoint(cx + 6, posY + 28);
            }
            g2.fillPolygon(moncong);
        }
    }

    public static void main(String[] args) {
        LatihanKeyListener frame = new LatihanKeyListener();
        frame.setVisible(true);
    }
}
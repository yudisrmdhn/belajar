package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class App {
    private JFrame frame;
    private DefaultTableModel tableModel;
    private JTable table;
    private int selectedRow = -1;

    public static void main(String[] args) {
        new App().showDashboard();
    }

    public void showDashboard() {
        frame = new JFrame("Kalkulator Gaji Karyawan");
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JLabel header = new JLabel("KALKULATOR GAJI KARYAWAN", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setOpaque(true);
        header.setBackground(new Color(88, 139, 242)); // warna baru
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(800, 50));

        String[] columns = {"ID", "Nama", "Jabatan", "Gaji Pokok", "Tunjangan", "Potongan", "Total"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);

        JPanel buttonPanel = new JPanel();

        JButton btnAdd = new JButton("Tambah");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Hapus");

        btnAdd.setBackground(new Color(76, 175, 80));      // hijau
        btnUpdate.setBackground(new Color(33, 150, 243)); // biru
        btnDelete.setBackground(new Color(244, 67, 54));  // merah

        btnAdd.setForeground(Color.WHITE);
        btnUpdate.setForeground(Color.WHITE);
        btnDelete.setForeground(Color.WHITE);

        btnAdd.addActionListener(e -> showForm(false));
        btnUpdate.addActionListener(e -> {
            selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                showForm(true);
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih data terlebih dahulu!");
            }
        });
        btnDelete.addActionListener(e -> deleteData());

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);

        frame.add(header, BorderLayout.NORTH);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    public void showForm(boolean isEdit) {
        JDialog dialog = new JDialog(frame, isEdit ? "Update Data" : "Tambah Data", true);
        dialog.setSize(360, 420);
        dialog.setLocationRelativeTo(frame);

        JPanel panel = new JPanel(new GridLayout(8, 2, 8, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtId = new JTextField();
        JTextField txtNama = new JTextField();
        JTextField txtJabatan = new JTextField();
        JTextField txtGaji = new JTextField();
        JTextField txtTunjangan = new JTextField();
        JTextField txtPotongan = new JTextField();

        JTextField txtTotal = new JTextField();
        txtTotal.setEditable(false);
        txtTotal.setBackground(new Color(230, 230, 230));

        Runnable hitungTotal = () -> {
            try {
                int gaji = txtGaji.getText().isEmpty() ? 0 : Integer.parseInt(txtGaji.getText().replace(".", ""));
                int tunjangan = txtTunjangan.getText().isEmpty() ? 0 : Integer.parseInt(txtTunjangan.getText().replace(".", ""));
                int potongan = txtPotongan.getText().isEmpty() ? 0 : Integer.parseInt(txtPotongan.getText().replace(".", ""));
                txtTotal.setText(formatAngka(gaji + tunjangan - potongan));
            } catch (Exception e) {
                txtTotal.setText("0");
            }
        };

        txtGaji.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) { hitungTotal.run(); }
        });
        txtTunjangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) { hitungTotal.run(); }
        });
        txtPotongan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) { hitungTotal.run(); }
        });

        if (isEdit) {
            txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtNama.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtJabatan.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtGaji.setText(tableModel.getValueAt(selectedRow, 3).toString().replace(".", ""));
            txtTunjangan.setText(tableModel.getValueAt(selectedRow, 4).toString().replace(".", ""));
            txtPotongan.setText(tableModel.getValueAt(selectedRow, 5).toString().replace(".", ""));
            hitungTotal.run();
        }

        panel.add(new JLabel("ID"));
        panel.add(txtId);
        panel.add(new JLabel("Nama"));
        panel.add(txtNama);
        panel.add(new JLabel("Jabatan"));
        panel.add(txtJabatan);
        panel.add(new JLabel("Gaji Pokok"));
        panel.add(txtGaji);
        panel.add(new JLabel("Tunjangan"));
        panel.add(txtTunjangan);
        panel.add(new JLabel("Potongan"));
        panel.add(txtPotongan);
        panel.add(new JLabel("Total Gaji"));
        panel.add(txtTotal);

        JButton btnSimpan = new JButton(isEdit ? "Update" : "Simpan");
        JButton btnBatal = new JButton("Batal");

        btnSimpan.setBackground(new Color(76, 175, 80));
        btnSimpan.setForeground(Color.WHITE);
        btnBatal.setBackground(new Color(97, 97, 97));
        btnBatal.setForeground(Color.WHITE);

        btnSimpan.addActionListener(e -> {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "ID belum terisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                txtId.requestFocus();
                return;
            }

            if (txtNama.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Username belum terisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                txtNama.requestFocus();
                return;
            }

            if (txtJabatan.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Jabatan belum terisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                txtJabatan.requestFocus();
                return;
            }

            if (txtGaji.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Gaji Pokok belum terisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                txtGaji.requestFocus();
                return;
            }

            if (txtTunjangan.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Tunjangan belum terisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                txtTunjangan.requestFocus();
                return;
            }

            if (txtPotongan.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Potongan belum terisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                txtPotongan.requestFocus();
                return;
            }

            // ===== VALIDASI FORMAT ANGKA =====
            try {
                Integer.parseInt(txtGaji.getText().replace(".", ""));
                Integer.parseInt(txtTunjangan.getText().replace(".", ""));
                Integer.parseInt(txtPotongan.getText().replace(".", ""));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Format angka tidak valid! Pastikan Gaji, Tunjangan, dan Potongan berisi angka.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // ===== PROSES SIMPAN DATA =====
            Object[] data = {
                    txtId.getText(),
                    txtNama.getText(),
                    txtJabatan.getText(),
                    formatAngka(Integer.parseInt(txtGaji.getText().replace(".", ""))),
                    formatAngka(Integer.parseInt(txtTunjangan.getText().replace(".", ""))),
                    formatAngka(Integer.parseInt(txtPotongan.getText().replace(".", ""))),
                    txtTotal.getText()
            };

            if (isEdit) {
                for (int i = 0; i < data.length; i++) {
                    tableModel.setValueAt(data[i], selectedRow, i);
                }
                JOptionPane.showMessageDialog(dialog, "Data berhasil diupdate!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } else {
                tableModel.addRow(data);
                JOptionPane.showMessageDialog(dialog, "Data berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            }
            dialog.dispose();
        });

        btnBatal.addActionListener(e -> dialog.dispose());

        panel.add(btnSimpan);
        panel.add(btnBatal);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    public void deleteData() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(frame, "Pilih data yang ingin dihapus!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(frame, "Yakin hapus data ini?");
        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(row);
            JOptionPane.showMessageDialog(frame, "Data berhasil dihapus!");
        }
    }

    private String formatAngka(int angka) {
        return String.format("%,d", angka).replace(",", ".");
    }
}
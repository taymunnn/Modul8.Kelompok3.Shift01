import javax.swing.*;
import java.awt.*;

public class Main {

    private static final String WATERMARK = "Kelompok03 Shift01";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Aplikasi Sapaan - " + WATERMARK);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(360, 250);
            frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));
            frame.setLocationRelativeTo(null);

            JLabel labelNama = new JLabel("Nama:");

            JTextField fieldNama = new JTextField(15);

            JCheckBox cekKapital = new JCheckBox("Huruf kapital");

            JButton tombolSapa = new JButton("Sapa");

            JLabel labelHasil = new JLabel("Masukkan nama lalu tekan Sapa.");

            JLabel labelWatermark = new JLabel(WATERMARK);
            labelWatermark.setForeground(Color.GRAY);
            labelWatermark.setFont(new Font("Arial", Font.ITALIC, 11));

            tombolSapa.addActionListener(e -> {
                String nama = fieldNama.getText().trim();

                if (nama.isEmpty()) {
                    labelHasil.setText("Nama belum diisi!");
                    return;
                }

                String hasil = "Halo, " + nama + "!";
                if (cekKapital.isSelected()) {
                    hasil = hasil.toUpperCase();
                }
                labelHasil.setText(hasil);
            });

            frame.add(labelNama);
            frame.add(fieldNama);
            frame.add(cekKapital);
            frame.add(tombolSapa);
            frame.add(labelHasil);
            frame.add(labelWatermark);

            frame.setVisible(true);
        });
    }
}

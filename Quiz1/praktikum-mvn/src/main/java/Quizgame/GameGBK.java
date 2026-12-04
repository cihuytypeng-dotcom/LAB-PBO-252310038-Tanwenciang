package Quizgame;


import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class GameGBK extends JFrame {

    int skorPlayer = 0;
    int skorComputer = 0;

    JLabel scorePlayer = new JLabel("0");
    JLabel scoreComputer = new JLabel("0");
    JLabel hasilPlayer = new JLabel("");
    JLabel hasilComputer = new JLabel("");

    Random random = new Random();

    String[] pilihan = {"batu", "gunting", "kertas"};

    public GameGBK() {
        setTitle("Game Batu Gunting Kertas");
        setSize(600, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        JLabel judul = new JLabel("SKOR", SwingConstants.CENTER);
        JPanel atas = new JPanel();
        atas.add(judul);
        atas.add(scorePlayer);
        atas.add(new JLabel(" - "));
        atas.add(scoreComputer);

        panel.add(atas, BorderLayout.NORTH);

        JPanel tengah = new JPanel(new GridLayout(1, 2));

        JPanel player = new JPanel();
        player.setLayout(new BoxLayout(player, BoxLayout.Y_AXIS));

        JPanel computer = new JPanel();
        computer.setLayout(new BoxLayout(computer, BoxLayout.Y_AXIS));

        player.add(new JLabel("PLAYER"));

        JButton batu = new JButton("BATU");
        JButton gunting = new JButton("GUNTING");
        JButton kertas = new JButton("KERTAS");

        player.add(batu);
        player.add(gunting);
        player.add(kertas);
        player.add(hasilPlayer);

        computer.add(new JLabel("COMPUTER"));
        computer.add(hasilComputer);

        tengah.add(player);
        tengah.add(computer);

        panel.add(tengah, BorderLayout.CENTER);
        add(panel);

        batu.addActionListener(e -> mainkan("batu"));
        gunting.addActionListener(e -> mainkan("gunting"));
        kertas.addActionListener(e -> mainkan("kertas"));
    }

    void mainkan(String player) {

        String computer =
            pilihan[random.nextInt(3)];

        hasilPlayer.setText(player);
        hasilComputer.setText(computer);

        String pesan;

        if (player.equals(computer)) {

            pesan = "DRAW";

        } else if (
            (player.equals("batu") &&
             computer.equals("gunting")) ||

            (player.equals("gunting") &&
             computer.equals("kertas")) ||

            (player.equals("kertas") &&
             computer.equals("batu"))
        ) {

            skorPlayer++;
            pesan = "PLAYER WINS";

        } else {

            skorComputer++;
            pesan = "COMPUTER WINS";
        }

        scorePlayer.setText(
            String.valueOf(skorPlayer));

        scoreComputer.setText(
            String.valueOf(skorComputer));

        JOptionPane.showMessageDialog(
            this, pesan, "Message",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new GameGBK().setVisible(true);
        });
    }
}

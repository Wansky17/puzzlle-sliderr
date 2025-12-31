import javax.swing.*;
import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SlidePuzzleGame extends JFrame {

    private CardLayout cards;
    private JPanel mainPanel;
    private int volumeLevel = 50;

    public SlidePuzzleGame() {
        setTitle("Tokyo Ghoul Puzzle");
        setSize(1024, 939); // ukuran sama dengan gambar menu
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cards = new CardLayout();
        mainPanel = new JPanel(cards);

        JPanel menuPanel = createMenuPanel();
        JPanel levelSelectPanel = createLevelSelectPanel();
        JPanel settingsPanel = createSettingsPanel();

        PuzzlePanel level1 = new PuzzlePanel("Level 1", "", "background1.jpg", false);
        PuzzlePanel level2 = new PuzzlePanel("Level 2", "l2_", "background_level2.jpg", true);

        mainPanel.add(menuPanel, "menu");
        mainPanel.add(levelSelectPanel, "levelSelect");
        mainPanel.add(settingsPanel, "settings");
        mainPanel.add(level1, "level1");
        mainPanel.add(level2, "level2");

        add(mainPanel);
        cards.show(mainPanel, "menu");

        // Jalankan musik di thread terpisah agar UI tidak freeze
        new Thread(() -> playBackgroundMusic("sound/ping-pong-427889.wav")).start();
    }

    // ===================== MUSIK BACKGROUND (VERSI PALING AMAN) =====================
    private void playBackgroundMusic(String filepath) {
        try {
            File file = new File(filepath);
            System.out.println("Exists? " + file.exists());

            AudioInputStream ais = AudioSystem.getAudioInputStream(file);

            AudioFormat baseFormat = ais.getFormat();
            AudioFormat decodedFormat = new AudioFormat(
                    AudioFormat.Encoding.PCM_SIGNED,
                    baseFormat.getSampleRate(),
                    16,
                    baseFormat.getChannels(),
                    baseFormat.getChannels() * 2,
                    baseFormat.getSampleRate(),
                    false
            );

            AudioInputStream dais = AudioSystem.getAudioInputStream(decodedFormat, ais);

            Clip clip = AudioSystem.getClip();
            clip.open(dais);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===================== MENU PANEL =====================
    private JPanel createMenuPanel() {

    JLayeredPane layer = new JLayeredPane();
    layer.setPreferredSize(new Dimension(1024, 939));

    JLabel bg = new JLabel(new ImageIcon("img/menu_full_button.png"));
    bg.setBounds(0, 0, 1024, 939);
    layer.add(bg, Integer.valueOf(0));

    JButton playBtn = new JButton();
    playBtn.setBounds(402, 280, 220, 60); // posisi final kamu
    playBtn.setOpaque(false);
    playBtn.setContentAreaFilled(false);
    playBtn.setBorderPainted(false);
    playBtn.addActionListener(e -> cards.show(mainPanel, "levelSelect"));
    layer.add(playBtn, Integer.valueOf(1));

    layer.add(playBtn, Integer.valueOf(1));


    JButton settingBtn = new JButton();
    settingBtn.setBounds(402, 480, 220, 60); // posisi final kamu
    settingBtn.setOpaque(false);
    settingBtn.setContentAreaFilled(false);
    settingBtn.setBorderPainted(false);
    settingBtn.addActionListener(e -> cards.show(mainPanel, "settings"));
    layer.add(settingBtn, Integer.valueOf(1));


    JButton exitBtn = new JButton();
    exitBtn.setBounds(402, 680, 220, 60); // posisi final kamu
    exitBtn.setOpaque(false);
    exitBtn.setContentAreaFilled(false);
    exitBtn.setBorderPainted(false);
    exitBtn.addActionListener(e -> System.exit(0));
    layer.add(exitBtn, Integer.valueOf(1));

    JPanel wrapper = new JPanel(new BorderLayout());
    wrapper.add(layer);

    return wrapper;
}


    // ===================== LEVEL SELECT =====================
    private JPanel createLevelSelectPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.BLACK);

        JLabel title = new JLabel("LEVEL SELECT", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 40));
        title.setForeground(Color.WHITE);

        JPanel center = new JPanel(new GridLayout(2, 1, 10, 10));
        center.setOpaque(false);

        JButton level1Btn = new JButton("LEVEL 1");
        styleLevelButton(level1Btn);
        level1Btn.addActionListener(e -> cards.show(mainPanel, "level1"));

        JButton level2Btn = new JButton("LEVEL 2");
        styleLevelButton(level2Btn);
        level2Btn.addActionListener(e -> cards.show(mainPanel, "level2"));

        center.add(level1Btn);
        center.add(level2Btn);

        JButton backBtn = new JButton("Kembali ke Menu");
        backBtn.setFont(new Font("Arial", Font.BOLD, 18));
        backBtn.addActionListener(e -> cards.show(mainPanel, "menu"));

        panel.add(title, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        return panel;
    }

    private void styleLevelButton(JButton btn) {
        btn.setFont(new Font("Arial", Font.BOLD, 24));
        btn.setBackground(new Color(200, 0, 0));
        btn.setForeground(Color.YELLOW);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 3));
    }

    // ===================== SETTINGS PANEL =====================
    private JPanel createSettingsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.DARK_GRAY);

        JLabel title = new JLabel("SETTINGS", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 40));
        title.setForeground(Color.WHITE);

        JPanel center = new JPanel(new GridLayout(2, 1, 10, 10));
        center.setOpaque(false);

        JLabel volumeLabel = new JLabel("Volume: " + volumeLevel, SwingConstants.CENTER);
        volumeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        volumeLabel.setForeground(Color.WHITE);

        JSlider volumeSlider = new JSlider(0, 100, volumeLevel);
        volumeSlider.setMajorTickSpacing(20);
        volumeSlider.setMinorTickSpacing(5);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);
        volumeSlider.addChangeListener(e -> {
        volumeLevel = volumeSlider.getValue();
        volumeLabel.setText("Volume: " + volumeLevel);
        });

        center.add(volumeLabel);
        center.add(volumeSlider);

        JButton backBtn = new JButton("Kembali ke Menu");
        backBtn.setFont(new Font("Arial", Font.BOLD, 18));
        backBtn.addActionListener(e -> cards.show(mainPanel, "menu"));

        panel.add(title, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        return panel;
    }

    // ===================== PUZZLE PANEL =====================
    class PuzzlePanel extends JPanel {

        private final int SIZE = 3;
        private JButton[] buttons = new JButton[9];
        private int blankIndex;
        private boolean gameActive = false;

        private JLabel turnLabel;
        private JLabel timerLabel;
        private JLabel winLabel;
        private JButton restartButton;
        private JButton backToMenuButton;
        private JButton backToLevelSelectButton;

        private javax.swing.Timer timer;
        private int seconds = 0;
        private int turns = 0;

        private String levelName;
        private String prefix;
        private String backgroundImage;
        private boolean usePrefixForNumber;

        public PuzzlePanel(String levelName, String prefix, String backgroundImage, boolean usePrefixForNumber) {
            this.levelName = levelName;
            this.prefix = prefix;
            this.backgroundImage = backgroundImage;
            this.usePrefixForNumber = usePrefixForNumber;

            setLayout(new BorderLayout());

            JButton startBtn = new JButton("START " + levelName);
            startBtn.setFont(new Font("Arial", Font.BOLD, 25));
            startBtn.addActionListener(e -> startGame());

            JPanel top = new JPanel();
            top.setOpaque(false);
            top.add(startBtn);
            add(top, BorderLayout.NORTH);

            JPanel board = new JPanel(new GridLayout(SIZE, SIZE, 8, 8));
            board.setOpaque(false);
            board.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            for (int i = 0; i < 9; i++) {
                JButton btn = new JButton();
                btn.setFocusPainted(false);
                btn.setContentAreaFilled(false);
                btn.setOpaque(true);
                btn.setBackground(Color.WHITE);
                btn.setBorder(BorderFactory.createLineBorder(Color.decode("#696969"), 3));

                final int index = i;
                btn.addActionListener(e -> moveTile(index));

                buttons[i] = btn;
                board.add(btn);
            }

            add(board, BorderLayout.CENTER);

            JPanel bottom = new JPanel(new GridLayout(6, 1));
            bottom.setOpaque(false);

            turnLabel = new JLabel("Turns: 0", SwingConstants.CENTER);
            turnLabel.setFont(new Font("Arial", Font.BOLD, 20));
            turnLabel.setForeground(Color.WHITE);

            timerLabel = new JLabel("Time: 0s", SwingConstants.CENTER);
            timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
            timerLabel.setForeground(Color.WHITE);

            winLabel = new JLabel("", SwingConstants.CENTER);
            winLabel.setFont(new Font("Arial", Font.BOLD, 22));
            winLabel.setForeground(Color.YELLOW);

            restartButton = new JButton("Main Lagi");
            restartButton.setFont(new Font("Arial", Font.BOLD, 18));
            restartButton.addActionListener(e -> startGame());
            restartButton.setVisible(false);

            backToMenuButton = new JButton("Kembali ke Menu");
            backToMenuButton.setFont(new Font("Arial", Font.BOLD, 18));
            backToMenuButton.addActionListener(e -> cards.show(mainPanel, "menu"));
            backToMenuButton.setVisible(false);

            backToLevelSelectButton = new JButton("Kembali ke Level Select");
            backToLevelSelectButton.setFont(new Font("Arial", Font.BOLD, 18));
            backToLevelSelectButton.addActionListener(e -> cards.show(mainPanel, "levelSelect"));
            backToLevelSelectButton.setVisible(false);

            bottom.add(turnLabel);
            bottom.add(timerLabel);
            bottom.add(winLabel);
            bottom.add(restartButton);
            bottom.add(backToMenuButton);
            bottom.add(backToLevelSelectButton);

            add(bottom, BorderLayout.SOUTH);

            for (JButton btn : buttons) {
                btn.setIcon(loadIcon("blank.jpg"));
                btn.setEnabled(false);
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Image bg = new ImageIcon("img/" + backgroundImage).getImage();
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        }

        private void startGame() {
            gameActive = true;
            turns = 0;
            seconds = 0;

            turnLabel.setText("Turns: 0");
            timerLabel.setText("Time: 0s");
            winLabel.setText("");
            restartButton.setVisible(false);
            backToMenuButton.setVisible(false);
            backToLevelSelectButton.setVisible(false);

            startTimer();

            List<String> list = new ArrayList<>();
            for (int i = 1; i <= 8; i++) {
                String name;
                if (usePrefixForNumber) {
                    name = prefix + i + ".jpg";
                } else {
                    name = i + ".jpg";
                }
                list.add(name);
            }
            list.add("blank.jpg");

            do {
                Collections.shuffle(list);
            } while (!isSolvable(list));

            for (int i = 0; i < 9; i++) {
                String name = list.get(i);
                buttons[i].setIcon(loadIcon(name));
                buttons[i].setEnabled(true);

                if (name.equals("blank.jpg")) {
                    blankIndex = i;
                    buttons[i].setEnabled(false);
                }
            }
        }

        private void moveTile(int index) {
            if (!gameActive) return;

            if (isAdjacent(index, blankIndex)) {
                buttons[blankIndex].setIcon(buttons[index].getIcon());
                buttons[blankIndex].setEnabled(true);

                buttons[index].setIcon(loadIcon("blank.jpg"));
                buttons[index].setEnabled(false);

                blankIndex = index;
                turns++;
                turnLabel.setText("Turns: " + turns);

                if (checkWin()) {
                    gameActive = false;
                    if (timer != null) timer.stop();

                    for (JButton btn : buttons) btn.setEnabled(false);

                    JOptionPane.showMessageDialog(
                            this,
                            levelName + " COMPLETE!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    winLabel.setText(levelName + " Selesai!");
                    restartButton.setVisible(true);
                    backToMenuButton.setVisible(true);
                    backToLevelSelectButton.setVisible(true);
                }
            }
        }

        private boolean isAdjacent(int a, int b) {
            int r1 = a / SIZE, c1 = a % SIZE;
            int r2 = b / SIZE, c2 = b % SIZE;
            return (r1 == r2 && Math.abs(c1 - c2) == 1) ||
                   (c1 == c2 && Math.abs(r1 - r2) == 1);
        }

        private boolean checkWin() {
            for (int i = 0; i < 8; i++) {
                String expected;
                if (usePrefixForNumber) {
                    expected = prefix + (i + 1) + ".jpg";
                } else {
                    expected = (i + 1) + ".jpg";
                }
                ImageIcon icon = (ImageIcon) buttons[i].getIcon();
                String actual = icon.getDescription();
                if (!expected.equals(actual)) return false;
            }
            return true;
        }

        private boolean isSolvable(List<String> arr) {
            int inv = 0;
            for (int i = 0; i < 8; i++) {
                for (int j = i + 1; j < 9; j++) {
                    if (!arr.get(i).equals("blank.jpg") &&
                        !arr.get(j).equals("blank.jpg") &&
                        arr.get(i).compareTo(arr.get(j)) > 0) {
                        inv++;
                    }
                }
            }
            return inv % 2 == 0;
        }

        private ImageIcon loadIcon(String name) {
            ImageIcon icon = new ImageIcon("img/" + name);
            icon.setDescription(name);

            int size = getWidth() / SIZE - 80;
            if (size <= 0) size = 150;

            Image scaled = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);

            ImageIcon finalIcon = new ImageIcon(scaled);
            finalIcon.setDescription(name);
            return finalIcon;
        }

        private void startTimer() {
            if (timer != null) timer.stop();
            timer = new javax.swing.Timer(1000, e -> {
                seconds++;
                timerLabel.setText("Time: " + seconds + "s");
            });
            timer.start();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SlidePuzzleGame().setVisible(true));
    }
}
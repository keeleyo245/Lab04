import javax.swing.*;
import java.awt.*;
import java.util.Random;

    public class FortuneTellerFrame extends javax.swing.JFrame {

            JPanel mainPnl;
            JPanel iconPnl;
            JPanel displayPnl;
            JPanel controlPnl;

            JLabel iconLbl;
            ImageIcon tellerIcon;

            JScrollPane scroller;
            JTextArea fortuneDisplay;

            JButton fortuneBtn;
            JButton quitBtn;

            java.util.Random rnd = new java.util.Random();

            int curDex = -1; //index of current fortune, used to prevent return the same fortune in a row

            String[] fortunes = {"You will have a great day!",
                                 "You will have a great weekend!",
                                 "You will have a great month!",
                                 "You will have a great year!",
                                 "You will have a great life!",
                                 "Get Bent!",
                                 "Try Harder!",
                                 "Go use a magic 8 ball!",
                                 "Get some sleep.",
                                 "You need a Snack.",
                                 "Money will be coming your way!",
                                 "The future is bright."};

            public FortuneTellerFrame()
            {
                super("Fortune Teller");

                mainPnl = new JPanel();
                mainPnl.setLayout(new BorderLayout());
                add(mainPnl);

                createIconPanel();
                createDisplayPanel();
                createControlPanel();

                Toolkit kit = Toolkit.getDefaultToolkit();
                Dimension screenSize = kit.getScreenSize();
                int width = (int) (screenSize.width * 0.75);
                int height = (int) (screenSize.height * 0.75);
                setSize(width, height);
                setLocationRelativeTo(null); // center on screen

                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                setVisible(true);
            }

        private void createControlPanel() {

            controlPnl = new JPanel();
            mainPnl.add(controlPnl, BorderLayout.SOUTH);
            controlPnl.setLayout(new GridLayout(1,2));
            fortuneBtn = new JButton("Get a Fortune");
            quitBtn = new JButton("Quit");

            fortuneBtn.setFont(new Font("Times New Roman", Font.BOLD, 14));
            quitBtn.setFont(new Font("Times New Roman", Font.BOLD, 14));

            controlPnl.add(fortuneBtn);
            controlPnl.add(quitBtn);

            fortuneBtn.addActionListener(e -> {
                int newDex;
                do {
                    newDex = rnd.nextInt(fortunes.length);
                } while (newDex == curDex);

                fortuneDisplay.append(fortunes[newDex] + "\n");
                curDex = newDex;
            });


            quitBtn.addActionListener(e -> System.exit(0));
        }

        private void createDisplayPanel()
            {

                displayPnl = new JPanel();
                fortuneDisplay = new JTextArea(10, 30);
                fortuneDisplay.setEditable(false);
                scroller = new JScrollPane(fortuneDisplay);
                displayPnl.add(scroller);
                mainPnl.add(displayPnl, BorderLayout.CENTER);
                fortuneDisplay.setFont(new Font("Arial", Font.PLAIN, 16));
            }

        private void createIconPanel()
        {
            iconPnl = new JPanel();

            tellerIcon = new ImageIcon("src/fortune-telling-8392381_1280.jpg");
            Image image = tellerIcon.getImage(); // extract the Image object
            Image scaled = image.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            tellerIcon = new ImageIcon(scaled);

            // iconLbl = new JLabel(tellerIcon);
            iconLbl = new JLabel("Fortune Teller", tellerIcon, JLabel.CENTER);
            // Obscure code to align the text to the Icon!
            iconLbl.setVerticalTextPosition(JLabel.BOTTOM);
            iconLbl.setHorizontalTextPosition(JLabel.CENTER);
            iconLbl.setFont(new Font("Arial", Font.BOLD, 36));

            iconPnl.add(iconLbl);
            mainPnl.add(iconPnl, BorderLayout.NORTH);
        }
    }



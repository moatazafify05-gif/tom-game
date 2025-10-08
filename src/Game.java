import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class Game extends JFrame implements KeyListener,ActionListener {

    JLabel jerry;
    JLabel tom;
    JLabel home;
    JLabel text;
    ImageIcon tomIcon;
    ImageIcon jerryIcon;
    ImageIcon mainIcon;
    Timer timer;
    JButton startbtn = new JButton();
    JButton exitbtn = new JButton();
    ActionListener actionListener;
    File file ;
    Clip clip;

    Game() {
        startbtn.setBounds(300,540,200,50);
        startbtn.setFocusable(false);
        startbtn.setText("START");
        startbtn.setFont(new Font("",35,25));
        startbtn.setBackground(Color.GRAY);
        startbtn.addActionListener(this);
        exitbtn.setBounds(300,610,200,50);
        exitbtn.setFocusable(false);
        exitbtn.setText("EXIT");
        exitbtn.setFont(new Font("",35,25));
        exitbtn.setBackground(Color.GRAY);
        exitbtn.addActionListener(this);
        startbtn.setVisible(true);
        exitbtn.setVisible(true);
        this.setTitle("Tom & Jerry");
        this.getContentPane().setBackground(Color.BLACK);
        this.setResizable(false);
        this.setSize(800, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        file = new File("C:\\Users\\hp\\Downloads\\8d82b5_Tom_and_Jerry_Theme_Song.wav");
        AudioInputStream audiostream = null;
        try {
            audiostream = AudioSystem.getAudioInputStream(file);
        } catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            clip = AudioSystem.getClip();
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
        try {
            clip.open(audiostream);
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.add(startbtn);
        this.add(exitbtn);


        tomIcon = new ImageIcon("C:\\Users\\hp\\OneDrive\\Desktop\\java-training\\training.java\\miniGame\\tomas.png");
        Image tomImg = tomIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        jerryIcon = new ImageIcon("C:\\Users\\hp\\OneDrive\\Afbeeldingen\\Screenshots\\jerry4.png");
        Image jerryImg = jerryIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        mainIcon = new ImageIcon("C:\\Users\\hp\\Desktop\\java-training\\training.java\\miniGame\\mainlogo.png");
        Image mainImg = mainIcon.getImage().getScaledInstance(500,500,Image.SCALE_SMOOTH);

        tom = new JLabel(new ImageIcon(tomImg));
        tom.setBounds(500, 500, 100, 100);

        jerry = new JLabel(new ImageIcon(jerryImg));
        jerry.setBounds(100, 100, 100, 100);

        home = new JLabel(new ImageIcon(mainImg));
        home.setBounds(80,10,600,600);
        this.add(home);

        this.addKeyListener(this);
        this.setFocusable(true);
        timer = new Timer(80, e -> moveTomas());

        text = new JLabel("Tom caught you");
        text.setBounds(270,400,600,100);
        text.setForeground(Color.GREEN);
        text.setBackground(Color.black);
        text.setFont(new Font("consolas",2,35));
        text.setOpaque(true);
        text.setVisible(false);
        this.add(text);

        this.setVisible(true);


    }
    @Override
    public void keyPressed(KeyEvent e) {
        int x = jerry.getX();
        int y = jerry.getY();

        switch (e.getKeyCode()) {
            case KeyEvent.VK_A:
                jerry.setLocation(x - 10, y);
                break;
            case KeyEvent.VK_D:
                jerry.setLocation(x + 10, y);
                break;
            case KeyEvent.VK_W:
                jerry.setLocation(x, y - 10);
                break;
            case KeyEvent.VK_S:
                jerry.setLocation(x, y + 10);
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }


    private void moveTomas() {
        int a = jerry.getX();
        int b = jerry.getY();
        int x = tom.getX();
        int y = tom.getY();

        if (x < a) x += 8;
        if (x > a) x -= 8;
        if (y < b) y += 8;
        if (y > b) y -= 8;

        tom.setLocation(x, y);
        if (tom.getBounds().intersects(jerry.getBounds())) {
            timer.stop();
            clip.stop();
            startbtn.setVisible(true);
            exitbtn.setVisible(true);
            this.remove(tom);
            this.remove(jerry);
            this.repaint();
            text.setVisible(true);


        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()== startbtn){
            this.add(tom);
            this.add(jerry);
            this.repaint();
            timer.start();
            clip.start();
            startbtn.setVisible(false);
            exitbtn.setVisible(false);
            this.remove(home);
        }
        if (e.getSource() == exitbtn){
            return;

        }
    }
}






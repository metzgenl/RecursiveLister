import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import static java.lang.System.out;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import static java.nio.file.StandardOpenOption.CREATE;
import javax.swing.JFileChooser;
import java.util.stream.Stream;

public class RecursiveLister extends JFrame {

    JPanel mainPnl;
    JPanel controlPnl;
    JPanel viewPnl;
    JPanel titlePnl;

    JTextArea fileDisplayTxt;
    JScrollPane scroller;

    JLabel titleLbl;

    JButton quitBtn;
    JButton startBtn;


    public RecursiveLister() {
        super("Recursive File Select");

        mainPnl = new JPanel(new BorderLayout());
        add(mainPnl);

        createControlPnl();
        mainPnl.add(controlPnl, BorderLayout.SOUTH);

        createViewPnl();
        mainPnl.add(viewPnl, BorderLayout.CENTER);

        createTitlePnl();
        mainPnl.add(titlePnl, BorderLayout.NORTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 800);
        setVisible(true);
    }

    public void createControlPnl() {
        controlPnl = new JPanel();
        controlPnl.setLayout(new GridLayout(1, 2));

        //Quit button
        quitBtn = new JButton("Quit");
        controlPnl.add(quitBtn);
        quitBtn.addActionListener(e -> {
            System.exit(0);
        });

        // Start File choosing
        startBtn = new JButton("Start");
        controlPnl.add(startBtn);
        startBtn.addActionListener(e -> {
            fileDisplayTxt.setText("");

            File selectedFile;
            JFileChooser chooser = new JFileChooser();

            Stack<File> stack = new Stack<>();

            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
            {
                selectedFile = chooser.getSelectedFile();
                stack.push(selectedFile);

                while(!stack.isEmpty())
                {
                    File f = stack.pop();

                    File [] dList = f.listFiles();

                    if(dList != null){
                        for (File sf : dList){
                            if (sf.isFile()){
                                fileDisplayTxt.append(sf.getAbsolutePath() + "\n");
                            }
                            else if (sf.isDirectory() )
                            {
                                stack.push(sf);
                            }

                        }
                    }
                }

            }
        });
    }

    public void createViewPnl() {
        viewPnl = new JPanel();
        viewPnl.setLayout(new GridLayout(1, 1));

        fileDisplayTxt = new JTextArea();
        fileDisplayTxt.setEditable(false);
        scroller = new JScrollPane(fileDisplayTxt);

        viewPnl.add(scroller);
    }

    public void createTitlePnl() {
        titlePnl = new JPanel(new BorderLayout());
        titlePnl.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        titleLbl = new JLabel("View your sub directory below!", SwingConstants.CENTER); //Make label nice and center
        titleLbl.setFont(new Font("SansSerif", Font.BOLD, 18));

        titlePnl.add(titleLbl, BorderLayout.CENTER);
    }

    public static void main(String[] args) {

        new RecursiveLister();
    }
}
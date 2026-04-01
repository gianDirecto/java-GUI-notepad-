package NotepadGUIProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class NotepadFrame extends JFrame {
    private JTextArea txtArea;
    private JPanel mainPnl;
    private JMenuBar menuBar;
    private JMenu fileMenu;
    private JMenu exitMenu;
    private JMenuItem openMenuItem;
    private JMenuItem saveMenuItem;
    private JMenuItem exitMenuItem;
    private JScrollPane scrollPane;
    private JFileChooser fileChooser;
    private FileHandler fileHandler;
    private TextDocument textDocument;
    private File selectedFile;

    public NotepadFrame() {
        this.setSize(800, 700);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        fileHandler = new FileHandler();
        fileChooser = new JFileChooser();

        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());

        menuBar = new JMenuBar();

        fileMenu = new JMenu("File");
        menuBar.add(fileMenu);

        openMenuItem = new JMenuItem("Open");
        openMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openFile();
            }
        });
        fileMenu.add(openMenuItem);

        saveMenuItem = new JMenuItem("Save");
        saveMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveFile();
            }
        });
        fileMenu.add(saveMenuItem);

        exitMenu = new JMenu("Exit");
        menuBar.add(exitMenu);

        exitMenuItem = new JMenuItem("Exit Application");
        exitMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exitApp();
            }
        });
        exitMenu.add(exitMenuItem);

        txtArea = new JTextArea();
        scrollPane = new JScrollPane(txtArea);
        mainPnl.add(scrollPane, BorderLayout.CENTER);

        this.setJMenuBar(menuBar);
        this.add(mainPnl);
        this.setVisible(true);
    }

    public void openFile() {
        try {
            int result = fileChooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                // Get selected file
                selectedFile = fileChooser.getSelectedFile();

                // Pass file to Logic class
                String content = fileHandler.readFile(selectedFile);

                // Create document object
                textDocument = new TextDocument(selectedFile.getName(), selectedFile.getAbsolutePath(), content);

                // Display content
                txtArea.setText(textDocument.getContent());
                this.setTitle(textDocument.getFileName());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void saveFile() {
        try {
            int result = fileChooser.showSaveDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                selectedFile = fileChooser.getSelectedFile();

                // Ensure .txt extension
                if (!selectedFile.getName().toLowerCase().endsWith(".txt")) {
                    selectedFile = new File(selectedFile.getAbsolutePath() + ".txt");
                }

                // Create or update document
                if (textDocument == null) {
                    // First save: create TextDocument
                    textDocument = new TextDocument(selectedFile.getName(), selectedFile.getAbsolutePath(), txtArea.getText());
                } else {
                    // Update existing document
                    textDocument.setFileName(selectedFile.getName());
                    textDocument.setFilePath(selectedFile.getAbsolutePath());
                    textDocument.setContent(txtArea.getText());
                }

                // Save file using the path stored in TextDocument
                fileHandler.saveFile(new File(textDocument.getFilePath()), textDocument.getContent());
                this.setTitle(textDocument.getFileName());
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void exitApp() {
        System.exit(0);
    }

    public static void main(String[] args) {
        new NotepadFrame();
    }
}

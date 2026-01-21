import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.DecimalFormat;

public class DocumentAnalyzer extends JFrame {

    private JButton selectButton;
    private JButton resetButton;
    private JLabel fileNameLabel;
    private JLabel fileSizeLabel;
    private JLabel wordCountLabel;
    private JLabel charCountLabel;
    private JLabel longestWordLabel;
    private JLabel avgWordLengthLabel;
    private JProgressBar progressBar;
    private JLabel statusLabel;

    public DocumentAnalyzer() {
        setTitle("File Size Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(new Color(248, 249, 250));

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("File Size Calculator");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(new Color(33, 37, 41));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subTitleLabel = new JLabel("Smart statistics for your documents");
        subTitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subTitleLabel.setForeground(new Color(108, 117, 125));
        subTitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        headerPanel.add(subTitleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Stats Grid
        JPanel contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(new GridLayout(3, 2, 20, 20));

        fileNameLabel = createStatCard(contentPanel, "FILENAME", "No file selected");
        fileSizeLabel = createStatCard(contentPanel, "FILE SIZE", "0 KB");
        wordCountLabel = createStatCard(contentPanel, "WORD COUNT", "0");
        charCountLabel = createStatCard(contentPanel, "CHARACTERS", "0");
        longestWordLabel = createStatCard(contentPanel, "LONGEST WORD", "N/A");
        avgWordLengthLabel = createStatCard(contentPanel, "AVG WORD LENGTH", "0.0");

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Footer Actions
        JPanel footerPanel = new JPanel();
        footerPanel.setOpaque(false);
        footerPanel.setLayout(new BorderLayout(10, 15));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setOpaque(false);

        selectButton = new JButton("Select Document");
        styleButton(selectButton, new Color(13, 110, 253), Color.BLACK);
        selectButton.addActionListener(e -> selectFile());

        resetButton = new JButton("Clear All");
        styleButton(resetButton, new Color(220, 53, 69), Color.BLACK);
        resetButton.addActionListener(e -> resetStats());
        resetButton.setEnabled(false);

        buttonPanel.add(selectButton);
        buttonPanel.add(resetButton);

        statusLabel = new JLabel("Ready to analyze", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        statusLabel.setForeground(new Color(173, 181, 189));

        progressBar = new JProgressBar();
        progressBar.setVisible(false);
        progressBar.setIndeterminate(true);
        progressBar.setPreferredSize(new Dimension(100, 6));

        JPanel bottomWrapper = new JPanel(new BorderLayout(5, 5));
        bottomWrapper.setOpaque(false);
        bottomWrapper.add(statusLabel, BorderLayout.NORTH);
        bottomWrapper.add(progressBar, BorderLayout.SOUTH);

        footerPanel.add(buttonPanel, BorderLayout.NORTH);
        footerPanel.add(bottomWrapper, BorderLayout.SOUTH);

        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void styleButton(JButton btn, Color bg, Color fg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Simple hover effect simulated by changing brightness on rollover
        // (Native LAF might override some, but we try)
    }

    private JLabel createStatCard(JPanel container, String title, String initialValue) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 226, 230), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
        titleLbl.setForeground(new Color(173, 181, 189));

        JLabel valueLbl = new JLabel(initialValue);
        valueLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        valueLbl.setForeground(new Color(33, 37, 41));

        card.add(titleLbl, BorderLayout.NORTH);
        card.add(valueLbl, BorderLayout.CENTER);

        container.add(card);
        return valueLbl;
    }

    private void selectFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select a Document");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Documents (*.txt, *.pdf, *.md)", "txt", "pdf", "md"));
        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            analyzeFile(selectedFile);
        }
    }

    private void resetStats() {
        fileNameLabel.setText("No file selected");
        fileSizeLabel.setText("0 KB");
        wordCountLabel.setText("0");
        charCountLabel.setText("0");
        longestWordLabel.setText("N/A");
        avgWordLengthLabel.setText("0.0");
        statusLabel.setText("Stats cleared");
        resetButton.setEnabled(false);
    }

    private void analyzeFile(File file) {
        progressBar.setVisible(true);
        statusLabel.setText("Analyzing " + file.getName() + "...");
        selectButton.setEnabled(false);
        resetButton.setEnabled(false);

        SwingWorker<AnalysisResult, Void> worker = new SwingWorker<>() {
            @Override
            protected AnalysisResult doInBackground() throws Exception {
                return performAnalysis(file);
            }

            @Override
            protected void done() {
                try {
                    AnalysisResult res = get();
                    updateUI(res);
                    statusLabel.setText("Analysis complete!");
                    resetButton.setEnabled(true);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(DocumentAnalyzer.this,
                            "Error analyzing file: " + e.getMessage(), "Analysis Error", JOptionPane.ERROR_MESSAGE);
                    statusLabel.setText("Error occurred during analysis.");
                } finally {
                    progressBar.setVisible(false);
                    selectButton.setEnabled(true);
                }
            }
        };
        worker.execute();
    }

    private AnalysisResult performAnalysis(File file) {
        long fileSize = file.length();
        String fileName = file.getName();

        int wordCount = 0;
        int charCount = 0;
        String longestWord = "";
        long totalWordLength = 0;

        // Check if PDF (Basic handling - we mostly support text for content analysis)
        if (fileName.toLowerCase().endsWith(".pdf")) {
            // PDF text extraction requires libraries.
            // We'll report file size but might not be able to count words without
            // libraries.
            // For this project, we'll try to read as text and see if any strings are
            // recoverable,
            // but normally we'd warn the user.
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                charCount += line.length();
                // Basic word splitting
                String[] words = line.trim().split("[\\s\\p{Punct}]+");
                for (String word : words) {
                    if (word.isEmpty())
                        continue;
                    wordCount++;
                    totalWordLength += word.length();
                    if (word.length() > longestWord.length()) {
                        longestWord = word;
                    }
                }
            }
        } catch (IOException e) {
            // Handle error
        }

        double avgLength = wordCount > 0 ? (double) totalWordLength / wordCount : 0;

        return new AnalysisResult(fileName, fileSize, wordCount, charCount, longestWord, avgLength);
    }

    private void updateUI(AnalysisResult res) {
        String displayFileName = res.fileName;
        if (displayFileName.length() > 25) {
            displayFileName = displayFileName.substring(0, 10) + "..."
                    + displayFileName.substring(displayFileName.length() - 10);
        }
        fileNameLabel.setText(displayFileName);
        fileSizeLabel.setText(formatFileSize(res.fileSize));
        wordCountLabel.setText(String.format("%, d", res.wordCount));
        charCountLabel.setText(String.format("%, d", res.charCount));

        String lw = res.longestWord.isEmpty() ? "N/A" : res.longestWord;
        if (lw.length() > 15)
            lw = lw.substring(0, 12) + "...";
        longestWordLabel.setText(lw);

        avgWordLengthLabel.setText(new DecimalFormat("#.##").format(res.avgWordLength));
    }

    private String formatFileSize(long size) {
        if (size <= 0)
            return "0 B";
        final String[] units = new String[] { "B", "KB", "MB", "GB", "TB" };
        int digitGroups = (int) (Math.log10(size) / Math.log10(1024));
        return new DecimalFormat("#,##0.#").format(size / Math.pow(1024, digitGroups)) + " " + units[digitGroups];
    }

    private static class AnalysisResult {
        String fileName;
        long fileSize;
        int wordCount;
        int charCount;
        String longestWord;
        double avgWordLength;

        public AnalysisResult(String fileName, long fileSize, int wordCount, int charCount, String longestWord,
                double avgWordLength) {
            this.fileName = fileName;
            this.fileSize = fileSize;
            this.wordCount = wordCount;
            this.charCount = charCount;
            this.longestWord = longestWord;
            this.avgWordLength = avgWordLength;
        }
    }

    public static void main(String[] args) {
        // Run on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            DocumentAnalyzer app = new DocumentAnalyzer();
            app.setVisible(true);
        });
    }
}

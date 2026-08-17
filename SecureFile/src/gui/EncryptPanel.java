package gui;

import crypto.Encryptor;
import dragdrop.FileDropHandler;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.File;

public class EncryptPanel extends JPanel {

    private JLabel selectedFileLabel;
    private JLabel fileSizeLabel;
    private JLabel filePathLabel;

    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private JButton browseButton;
    private JButton encryptButton;

    private JCheckBox showPasswordCheckBox;

    private JProgressBar progressBar;
    private JProgressBar strengthBar;

    private JLabel statusLabel;
    private JLabel strengthLabel;

    private JPanel dropPanel;

    private File selectedFile;
    private FileDropHandler dropHandler;

    public EncryptPanel() {
        initializeUI();
    }

    private void initializeUI() {

        setLayout(new BorderLayout());

        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(8, 8, 8, 8);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel titleLabel =
                new JLabel(
                        "File Encryption"
                );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        contentPanel.add(
                titleLabel,
                gbc
        );

        // DROP AREA

        dropPanel = new JPanel();

        dropPanel.setPreferredSize(
                new Dimension(500, 120)
        );

        dropPanel.setBorder(
                new LineBorder(
                        Color.BLUE,
                        2
                )
        );

        JLabel dropLabel =
                new JLabel(
                        "DROP FILE HERE",
                        SwingConstants.CENTER
                );

        dropPanel.add(dropLabel);

        gbc.gridy++;

        contentPanel.add(
                dropPanel,
                gbc
        );

        // BROWSE

        browseButton =
                new JButton(
                        "Browse File"
                );

        gbc.gridy++;

        contentPanel.add(
                browseButton,
                gbc
        );

        // FILE NAME

        selectedFileLabel =
                new JLabel(
                        "No file selected"
                );

        gbc.gridy++;

        contentPanel.add(
                selectedFileLabel,
                gbc
        );

        // FILE SIZE

        fileSizeLabel =
                new JLabel(
                        "Size: -"
                );

        gbc.gridy++;

        contentPanel.add(
                fileSizeLabel,
                gbc
        );

        // FILE PATH

        filePathLabel =
                new JLabel(
                        "Path: -"
                );

        gbc.gridy++;

        contentPanel.add(
                filePathLabel,
                gbc
        );

        // DRAG DROP

        dropHandler =
                new FileDropHandler(
                        selectedFileLabel
                );

        dropPanel.setTransferHandler(
                dropHandler
        );

        // PASSWORD

        gbc.gridwidth = 1;

        JLabel passwordLabel =
                new JLabel(
                        "Password"
                );

        gbc.gridx = 0;
        gbc.gridy++;

        contentPanel.add(
                passwordLabel,
                gbc
        );

        passwordField =
                new JPasswordField();

        gbc.gridx = 1;

        contentPanel.add(
                passwordField,
                gbc
        );

        // CONFIRM PASSWORD

        JLabel confirmLabel =
                new JLabel(
                        "Confirm Password"
                );

        gbc.gridx = 0;
        gbc.gridy++;

        contentPanel.add(
                confirmLabel,
                gbc
        );

        confirmPasswordField =
                new JPasswordField();

        gbc.gridx = 1;

        contentPanel.add(
                confirmPasswordField,
                gbc
        );

        // SHOW PASSWORD

        showPasswordCheckBox =
                new JCheckBox(
                        "Show Password"
                );

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        contentPanel.add(
                showPasswordCheckBox,
                gbc
        );

        // PASSWORD STRENGTH

        strengthLabel =
                new JLabel(
                        "Password Strength"
                );

        gbc.gridy++;

        contentPanel.add(
                strengthLabel,
                gbc
        );

        strengthBar =
                new JProgressBar(
                        0,
                        100
                );

        strengthBar.setValue(0);
        strengthBar.setStringPainted(true);

        gbc.gridy++;

        contentPanel.add(
                strengthBar,
                gbc
        );

        // ENCRYPT BUTTON

        encryptButton =
                new JButton(
                        "Encrypt File"
                );

        gbc.gridy++;

        contentPanel.add(
                encryptButton,
                gbc
        );

        // PROGRESS BAR

        progressBar =
                new JProgressBar();

        progressBar.setStringPainted(true);

        gbc.gridy++;

        contentPanel.add(
                progressBar,
                gbc
        );

        // STATUS

        statusLabel =
                new JLabel(
                        "Ready"
                );

        gbc.gridy++;

        contentPanel.add(
                statusLabel,
                gbc
        );

        add(
                contentPanel,
                BorderLayout.CENTER
        );

        initializeEvents();
    }

    private void initializeEvents() {

        browseButton.addActionListener(e -> {

            JFileChooser chooser =
                    new JFileChooser();

            int result =
                    chooser.showOpenDialog(this);

            if(result ==
                    JFileChooser.APPROVE_OPTION) {

                selectedFile =
                        chooser.getSelectedFile();

                updateFileInfo(selectedFile);
            }
        });

        showPasswordCheckBox.addActionListener(e -> {

            if(showPasswordCheckBox.isSelected()) {

                passwordField.setEchoChar((char)0);
                confirmPasswordField.setEchoChar((char)0);

            } else {

                passwordField.setEchoChar('•');
                confirmPasswordField.setEchoChar('•');
            }
        });

        passwordField.getDocument()
                .addDocumentListener(
                        new DocumentListener() {

                            @Override
                            public void insertUpdate(
                                    DocumentEvent e) {

                                updateStrength();
                            }

                            @Override
                            public void removeUpdate(
                                    DocumentEvent e) {

                                updateStrength();
                            }

                            @Override
                            public void changedUpdate(
                                    DocumentEvent e) {

                                updateStrength();
                            }
                        });

        encryptButton.addActionListener(e -> {

            try {

                if(selectedFile == null &&
                        dropHandler.getSelectedFile() != null) {

                    selectedFile =
                            dropHandler.getSelectedFile();

                    updateFileInfo(selectedFile);
                }

                if(selectedFile == null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please select a file."
                    );

                    return;
                }

                String password =
                        new String(
                                passwordField.getPassword()
                        );

                String confirm =
                        new String(
                                confirmPasswordField.getPassword()
                        );

                if(password.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Password cannot be empty."
                    );

                    return;
                }

                if(!password.equals(confirm)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Passwords do not match."
                    );

                    return;
                }

                progressBar.setValue(0);

                statusLabel.setText(
                        "Encrypting..."
                );

                File encryptedFile =
                        Encryptor.encryptFile(
                                selectedFile,
                                password
                        );

                progressBar.setValue(100);

                statusLabel.setText(
                        "Encryption Successful"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Encryption Successful\n\n"
                                + "Output File:\n"
                                + encryptedFile.getName()
                                + "\n\nLocation:\n"
                                + encryptedFile.getParent()
                );

            } catch(Exception ex) {

                ex.printStackTrace();

                statusLabel.setText(
                        "Encryption Failed"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Encryption Failed:\n"
                                + ex.getMessage()
                );
            }
        });
    }

    private void updateFileInfo(File file) {

        selectedFileLabel.setText(
                file.getName()
        );

        double sizeKB =
                file.length() / 1024.0;

        fileSizeLabel.setText(
                String.format(
                        "Size: %.2f KB",
                        sizeKB
                )
        );

        filePathLabel.setText(
                "Path: "
                        + file.getAbsolutePath()
        );
    }

    private void updateStrength() {

        String password =
                new String(
                        passwordField.getPassword()
                );

        int score = 0;

        if(password.length() >= 6)
            score += 20;

        if(password.length() >= 10)
            score += 20;

        if(password.matches(".*[A-Z].*"))
            score += 20;

        if(password.matches(".*[a-z].*"))
            score += 10;

        if(password.matches(".*\\d.*"))
            score += 15;

        if(password.matches(".*[^A-Za-z0-9].*"))
            score += 15;

        strengthBar.setValue(score);

        if(score < 40) {

            strengthLabel.setText(
                    "Password Strength: Weak"
            );

        } else if(score < 70) {

            strengthLabel.setText(
                    "Password Strength: Medium"
            );

        } else if(score < 90) {

            strengthLabel.setText(
                    "Password Strength: Strong"
            );

        } else {

            strengthLabel.setText(
                    "Password Strength: Very Strong"
            );
        }
    }
}
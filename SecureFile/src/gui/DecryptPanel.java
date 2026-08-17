package gui;

import crypto.Decryptor;
import dragdrop.FileDropHandler;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.File;

public class DecryptPanel extends JPanel {

    private JLabel selectedFileLabel;
    private JLabel fileSizeLabel;
    private JLabel filePathLabel;

    private JPasswordField passwordField;

    private JButton browseButton;
    private JButton decryptButton;

    private JCheckBox showPasswordCheckBox;

    private JProgressBar progressBar;

    private JLabel statusLabel;

    private JPanel dropPanel;

    private File selectedFile;
    private FileDropHandler dropHandler;

    public DecryptPanel() {
        initializeUI();
    }

    private void initializeUI() {

        setLayout(new BorderLayout());

        JPanel contentPanel =
                new JPanel(new GridBagLayout());

        contentPanel.setBorder(
                new EmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        8,
                        8,
                        8,
                        8
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel titleLabel =
                new JLabel(
                        "File Decryption"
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
                new Dimension(
                        500,
                        120
                )
        );

        dropPanel.setBorder(
                new LineBorder(
                        Color.GREEN,
                        2
                )
        );

        JLabel dropLabel =
                new JLabel(
                        "DROP ENCRYPTED FILE HERE",
                        SwingConstants.CENTER
                );

        dropPanel.add(dropLabel);

        gbc.gridy++;

        contentPanel.add(
                dropPanel,
                gbc
        );

        // BROWSE BUTTON

        browseButton =
                new JButton(
                        "Browse Encrypted File"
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

        // DECRYPT BUTTON

        decryptButton =
                new JButton(
                        "Decrypt File"
                );

        gbc.gridy++;

        contentPanel.add(
                decryptButton,
                gbc
        );

        // PROGRESS BAR

        progressBar =
                new JProgressBar();

        progressBar.setStringPainted(
                true
        );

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

            if (result ==
                    JFileChooser.APPROVE_OPTION) {

                selectedFile =
                        chooser.getSelectedFile();

                updateFileInfo(selectedFile);
            }
        });

        showPasswordCheckBox.addActionListener(e -> {

            if (showPasswordCheckBox.isSelected()) {

                passwordField.setEchoChar(
                        (char) 0
                );

            } else {

                passwordField.setEchoChar(
                        '•'
                );
            }
        });

        decryptButton.addActionListener(e -> {

            try {

                if (selectedFile == null &&
                        dropHandler.getSelectedFile() != null) {

                    selectedFile =
                            dropHandler.getSelectedFile();

                    updateFileInfo(selectedFile);
                }

                if (selectedFile == null) {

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

                if (password.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Password cannot be empty."
                    );

                    return;
                }

                progressBar.setValue(0);

                statusLabel.setText(
                        "Decrypting..."
                );

                File decryptedFile =
                        Decryptor.decryptFile(
                                selectedFile,
                                password
                        );

                progressBar.setValue(100);

                statusLabel.setText(
                        "Decryption Successful"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Decryption Successful\n\n"
                                + "Output File:\n"
                                + decryptedFile.getName()
                                + "\n\nLocation:\n"
                                + decryptedFile.getParent()
                );

            } catch (Exception ex) {

                ex.printStackTrace();

                statusLabel.setText(
                        "Decryption Failed"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Wrong password or corrupted file."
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
}
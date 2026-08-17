package gui;

import utils.Constants;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JTabbedPane tabbedPane;

    private JPanel headerPanel;
    private JLabel titleLabel;
    private JButton themeButton;

    private boolean darkMode = true;

    public MainFrame() {
        initializeUI();
    }

    private void initializeUI() {

        setTitle(Constants.APP_TITLE);

        setSize(
                Constants.WINDOW_WIDTH,
                Constants.WINDOW_HEIGHT
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLayout(new BorderLayout());

        createHeader();
        createTabs();

        applyDarkTheme();

        setVisible(true);
    }

    private void createHeader() {

        headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        15,
                        10,
                        15
                )
        );

        titleLabel =
                new JLabel(
                        Constants.APP_TITLE
                );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        themeButton =
                new JButton("☀ Light Mode");

        themeButton.addActionListener(e -> {

            darkMode = !darkMode;

            if (darkMode) {

                applyDarkTheme();

            } else {

                applyLightTheme();
            }
        });

        headerPanel.add(
                titleLabel,
                BorderLayout.WEST
        );

        headerPanel.add(
                themeButton,
                BorderLayout.EAST
        );

        add(
                headerPanel,
                BorderLayout.NORTH
        );
    }

    private void createTabs() {

        tabbedPane =
                new JTabbedPane();

        tabbedPane.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        tabbedPane.addTab(
                Constants.ENCRYPT_TAB,
                new EncryptPanel()
        );

        tabbedPane.addTab(
                Constants.DECRYPT_TAB,
                new DecryptPanel()
        );

        add(
                tabbedPane,
                BorderLayout.CENTER
        );
    }

    private void applyDarkTheme() {

        headerPanel.setBackground(
                new Color(25, 25, 25)
        );

        titleLabel.setForeground(
                Color.WHITE
        );

        tabbedPane.setBackground(
                new Color(35, 35, 35)
        );

        tabbedPane.setForeground(
                Color.WHITE
        );

        themeButton.setText(
                "☀ Light Mode"
        );

        themeButton.setFocusPainted(false);
    }

    private void applyLightTheme() {

        headerPanel.setBackground(
                new Color(240, 240, 240)
        );

        titleLabel.setForeground(
                Color.BLACK
        );

        tabbedPane.setBackground(
                Color.WHITE
        );

        tabbedPane.setForeground(
                Color.BLACK
        );

        themeButton.setText(
                "🌙 Dark Mode"
        );

        themeButton.setFocusPainted(false);
    }
}
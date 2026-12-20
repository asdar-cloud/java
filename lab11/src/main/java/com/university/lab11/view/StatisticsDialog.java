package com.university.lab11.view;

import com.university.lab11.controller.TaskController;
import com.university.lab11.service.TaskStatistics;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Frame;

/**
 * Диалог со статистикой по задачам.
 */
public class StatisticsDialog extends JDialog {

    private StatisticsDialog(Frame owner, TaskController controller) {
        super(owner, "Статистика", true);

        TaskStatistics statistics = controller.statistics();

        JTextArea area = new JTextArea(statistics.format());
        area.setEditable(false);
        area.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 13));
        area.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JButton closeButton = new JButton("Закрыть");
        closeButton.addActionListener(event -> dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);

        setLayout(new BorderLayout());
        add(new JScrollPane(area), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        setPreferredSize(new Dimension(360, 320));
        pack();
    }

    public static void showDialog(Frame owner, TaskController controller) {
        StatisticsDialog dialog = new StatisticsDialog(owner, controller);
        dialog.setLocationRelativeTo(owner);
        dialog.setVisible(true);
    }
}

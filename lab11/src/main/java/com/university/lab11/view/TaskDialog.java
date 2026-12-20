package com.university.lab11.view;

import com.university.lab11.controller.OperationResult;
import com.university.lab11.controller.TaskController;
import com.university.lab11.model.Priority;
import com.university.lab11.model.RecurrenceUnit;
import com.university.lab11.model.RecurringTask;
import com.university.lab11.model.Task;
import com.university.lab11.model.TaskStatus;
import com.university.lab11.model.TaskType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Диалог создания и редактирования задачи.
 * Проверка ввода и обработка ошибок выполняются без вывода стектрейсов.
 */
public class TaskDialog extends JDialog {

    private static final Logger logger = LogManager.getLogger(TaskDialog.class);

    private final TaskController controller;
    private final Task existing;

    private boolean saved;

    private final JTextField titleField = new JTextField(24);
    private final JTextArea descriptionArea = new JTextArea(3, 24);
    private final JComboBox<Priority> priorityCombo = new JComboBox<>(Priority.values());
    private final JComboBox<TaskStatus> statusCombo = new JComboBox<>(TaskStatus.values());
    private final JTextField deadlineField = new JTextField(12);
    private final JComboBox<TaskType> typeCombo = new JComboBox<>(TaskType.values());
    private final JComboBox<RecurrenceUnit> recurrenceUnitCombo = new JComboBox<>(RecurrenceUnit.values());
    private final JSpinner intervalSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 365, 1));

    private TaskDialog(Frame owner, TaskController controller, Task existing) {
        super(owner, existing == null ? "Новая задача" : "Редактирование задачи", true);
        this.controller = controller;
        this.existing = existing;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        add(buildForm(), BorderLayout.CENTER);
        add(buildButtons(), BorderLayout.SOUTH);

        if (existing != null) {
            prefill(existing);
        } else {
            priorityCombo.setSelectedItem(Priority.MEDIUM);
            typeCombo.setSelectedItem(TaskType.SIMPLE);
        }
        updateRecurrenceControls();

        typeCombo.addActionListener(event -> updateRecurrenceControls());
        pack();
        setResizable(false);
    }

    private JPanel buildForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        addRow(panel, gbc, row++, "Название:", titleField);
        addRow(panel, gbc, row++, "Тип:", typeCombo);
        addRow(panel, gbc, row++, "Приоритет:", priorityCombo);
        addRow(panel, gbc, row++, "Статус:", statusCombo);
        addRow(panel, gbc, row++, "Срок (гггг-мм-дд):", deadlineField);
        addRow(panel, gbc, row++, "Единица повторения:", recurrenceUnitCombo);
        addRow(panel, gbc, row++, "Интервал:", intervalSpinner);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("Описание:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        panel.add(new JScrollPane(descriptionArea), gbc);

        if (existing != null) {
            typeCombo.setEnabled(false);
        }
        return panel;
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, java.awt.Component component) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(component, gbc);
    }

    private JPanel buildButtons() {
        JPanel panel = new JPanel();
        JButton saveButton = new JButton("Сохранить");
        JButton cancelButton = new JButton("Отмена");
        saveButton.addActionListener(event -> onSave());
        cancelButton.addActionListener(event -> dispose());
        panel.add(saveButton);
        panel.add(cancelButton);
        getRootPane().setDefaultButton(saveButton);
        return panel;
    }

    private void prefill(Task task) {
        titleField.setText(task.getTitle());
        descriptionArea.setText(task.getDescription());
        priorityCombo.setSelectedItem(task.getPriority());
        statusCombo.setSelectedItem(task.getStatus());
        deadlineField.setText(task.getDeadline() == null ? "" : task.getDeadline().toString());
        typeCombo.setSelectedItem(task.getType());
        if (task instanceof RecurringTask recurringTask) {
            recurrenceUnitCombo.setSelectedItem(recurringTask.getRecurrenceUnit());
            intervalSpinner.setValue(recurringTask.getInterval() > 0 ? recurringTask.getInterval() : 1);
        }
    }

    private void updateRecurrenceControls() {
        boolean recurring = typeCombo.getSelectedItem() == TaskType.RECURRING;
        recurrenceUnitCombo.setEnabled(recurring);
        intervalSpinner.setEnabled(recurring);
    }

    private void onSave() {
        LocalDate deadline;
        try {
            deadline = parseDeadline();
        } catch (DateTimeParseException exception) {
            showError("Неверный формат даты. Ожидается гггг-мм-дд, например 2026-01-31.");
            return;
        }

        String title = titleField.getText();
        String description = descriptionArea.getText();

        OperationResult result;
        if (existing == null) {
            TaskType type = (TaskType) typeCombo.getSelectedItem();
            RecurrenceUnit unit = type == TaskType.RECURRING
                    ? (RecurrenceUnit) recurrenceUnitCombo.getSelectedItem() : null;
            int interval = type == TaskType.RECURRING ? (Integer) intervalSpinner.getValue() : 0;
            result = controller.createTask(type, title, description,
                    (Priority) priorityCombo.getSelectedItem(), deadline, unit, interval);
        } else {
            result = controller.updateTask(existing, title, description,
                    (Priority) priorityCombo.getSelectedItem(),
                    (TaskStatus) statusCombo.getSelectedItem(), deadline);
        }

        if (result.success()) {
            saved = true;
            dispose();
        } else {
            logger.debug("Task dialog validation failed: {}", result.message());
            showError(result.message());
        }
    }

    private LocalDate parseDeadline() {
        String text = deadlineField.getText();
        if (text == null || text.isBlank()) {
            return null;
        }
        return LocalDate.parse(text.trim());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean showDialog(Frame owner, TaskController controller, Task existing) {
        TaskDialog dialog = new TaskDialog(owner, controller, existing);
        dialog.setMinimumSize(new Dimension(420, 320));
        dialog.setLocationRelativeTo(owner);
        dialog.setVisible(true);
        return dialog.saved;
    }
}

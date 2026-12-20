package com.university.lab11.view;

import com.university.lab11.controller.OperationResult;
import com.university.lab11.controller.TaskController;
import com.university.lab11.model.Task;
import com.university.lab11.service.TaskObserver;
import com.university.lab11.service.TaskSortStrategy;
import com.university.lab11.service.strategy.DeadlineSortStrategy;
import com.university.lab11.service.strategy.PrioritySortStrategy;
import com.university.lab11.service.strategy.TitleSortStrategy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;

/**
 * Главное окно приложения-планировщика (слой представления).
 * Реализует {@link TaskObserver}, чтобы автоматически обновляться при
 * изменении списка задач.
 */
public class MainFrame extends JFrame implements TaskObserver {

    private static final Logger logger = LogManager.getLogger(MainFrame.class);

    private final TaskController controller;
    private final TaskTableModel tableModel = new TaskTableModel();
    private final JTable table = new JTable(tableModel);
    private final JTextField searchField = new JTextField(18);
    private final JComboBox<TaskSortStrategy> sortCombo = new JComboBox<>(new TaskSortStrategy[]{
            new PrioritySortStrategy(),
            new DeadlineSortStrategy(),
            new TitleSortStrategy()
    });

    private String currentQuery = "";

    public MainFrame(TaskController controller) {
        super("Планировщик задач");
        this.controller = controller;
        controller.addObserver(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(buildToolbar(), BorderLayout.NORTH);
        add(buildTable(), BorderLayout.CENTER);

        setPreferredSize(new Dimension(940, 540));
        pack();
        setLocationRelativeTo(null);
        refresh();
        logger.info("Main window initialized.");
    }

    private JPanel buildToolbar() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        JButton addButton = new JButton("Добавить");
        JButton editButton = new JButton("Изменить");
        JButton deleteButton = new JButton("Удалить");
        JButton statisticsButton = new JButton("Статистика");
        JButton refreshButton = new JButton("Обновить");

        addButton.addActionListener(event -> onAdd());
        editButton.addActionListener(event -> onEdit());
        deleteButton.addActionListener(event -> onDelete());
        statisticsButton.addActionListener(event -> StatisticsDialog.showDialog(this, controller));
        refreshButton.addActionListener(event -> refresh());

        sortCombo.addActionListener(event -> refresh());

        toolbar.add(addButton);
        toolbar.add(editButton);
        toolbar.add(deleteButton);
        toolbar.add(statisticsButton);
        toolbar.add(refreshButton);
        toolbar.add(new JLabel("Сортировка:"));
        toolbar.add(sortCombo);
        toolbar.add(new JLabel("Поиск:"));
        toolbar.add(searchField);
        JButton searchButton = new JButton("Найти");
        searchButton.addActionListener(event -> {
            currentQuery = searchField.getText();
            refresh();
        });
        toolbar.add(searchButton);
        return toolbar;
    }

    private JScrollPane buildTable() {
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setReorderingAllowed(false);
        return new JScrollPane(table);
    }

    private void refresh() {
        TaskSortStrategy strategy = (TaskSortStrategy) sortCombo.getSelectedItem();
        List<Task> tasks = controller.searchSorted(currentQuery, strategy);
        tableModel.setTasks(tasks);
        logger.debug("Table refreshed: {} task(s), query='{}', sort={}",
                tasks.size(), currentQuery, strategy.getName());
    }

    @Override
    public void onTasksChanged() {
        SwingUtilities.invokeLater(this::refresh);
    }

    private void onAdd() {
        if (TaskDialog.showDialog(this, controller, null)) {
            refresh();
        }
    }

    private void onEdit() {
        Task task = selectedTask();
        if (task == null) {
            showInfo("Сначала выберите задачу в таблице.");
            return;
        }
        if (TaskDialog.showDialog(this, controller, task)) {
            refresh();
        }
    }

    private void onDelete() {
        Task task = selectedTask();
        if (task == null) {
            showInfo("Сначала выберите задачу в таблице.");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Удалить задачу «" + task.getTitle() + "»?",
                "Подтверждение", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            OperationResult result = controller.deleteTask(task.getId());
            if (!result.success()) {
                showInfo(result.message());
            }
            refresh();
        }
    }

    private Task selectedTask() {
        int row = table.getSelectedRow();
        if (row < 0 || row >= tableModel.getRowCount()) {
            return null;
        }
        return tableModel.getTaskAt(row);
    }

    private void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "Информация", JOptionPane.INFORMATION_MESSAGE);
    }
}

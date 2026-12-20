package com.university.lab11.view;

import com.university.lab11.model.Task;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Модель таблицы задач для JTable.
 */
public class TaskTableModel extends AbstractTableModel {

    private static final String[] COLUMNS = {
            "Название", "Приоритет", "Статус", "Срок", "Тип", "Повторение", "Описание"
    };

    private List<Task> tasks = new ArrayList<>();

    public void setTasks(List<Task> tasks) {
        this.tasks = new ArrayList<>(tasks);
        fireTableDataChanged();
    }

    public Task getTaskAt(int rowIndex) {
        return tasks.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return tasks.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMNS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Task task = tasks.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> task.getTitle();
            case 1 -> task.getPriority();
            case 2 -> task.getStatus();
            case 3 -> task.getDeadline() == null ? "—" : task.getDeadline().toString();
            case 4 -> task.getType().getTitle();
            case 5 -> ViewFormatting.recurrence(task);
            case 6 -> task.getDescription();
            default -> "";
        };
    }
}

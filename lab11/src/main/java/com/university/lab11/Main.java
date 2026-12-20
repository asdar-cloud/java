package com.university.lab11;

import com.university.lab11.controller.TaskController;
import com.university.lab11.factory.TaskFactory;
import com.university.lab11.repository.CsvTaskRepository;
import com.university.lab11.repository.TaskRepository;
import com.university.lab11.service.TaskService;
import com.university.lab11.service.TaskValidator;
import com.university.lab11.view.MainFrame;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.GraphicsEnvironment;
import java.nio.file.Path;

public class Main {

    private static final Path STORAGE_FILE = Path.of("data", "tasks.csv");

    public static void main(String[] args) {
        Logger logger = LogManager.getLogger(Main.class);
        logger.info("=== Lab 11 (Task Planner) Started ===");

        TaskFactory factory = new TaskFactory();
        TaskRepository repository = new CsvTaskRepository(STORAGE_FILE, factory);
        TaskValidator validator = new TaskValidator();
        TaskService service = new TaskService(repository, validator);
        TaskController controller = new TaskController(service, factory);

        logger.info("Loaded {} task(s) from storage.", controller.getAll().size());

        if (GraphicsEnvironment.isHeadless()) {
            logger.warn("Headless environment detected: the graphical interface cannot be started.");
            logger.info("=== Lab 11 Finished ===");
            return;
        }

        SwingUtilities.invokeLater(() -> {
            applyLookAndFeel(logger);
            MainFrame frame = new MainFrame(controller);
            frame.setVisible(true);
            logger.info("Graphical interface started.");
        });

        logger.info("=== Lab 11 Started (GUI ready) ===");
    }

    private static void applyLookAndFeel(Logger logger) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception exception) {
            logger.warn("Failed to apply system look and feel, using default: {}", exception.getMessage());
        }
    }
}

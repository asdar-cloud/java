// Разработать проект управления процессами на основе создания и реализации интерфейсов для следующих предметных областей:
// Полиграфические издания. Возможности: оформить договор; открыть\редактировать\верстать издание;
// отправить на печать; отказаться от издания; оплатить издание; возобновить\закрыть издание.
// Добавить специализированные методы для Книги, Журнала, Учебного пособия.


package com.university.publishing;

import com.university.publishing.interfaces.BookOperations;
import com.university.publishing.interfaces.MagazineOperations;
import com.university.publishing.interfaces.PrintPublication;
import com.university.publishing.interfaces.TextbookOperations;
import com.university.publishing.model.Book;
import com.university.publishing.model.Magazine;
import com.university.publishing.model.Textbook;
import com.university.publishing.service.PublishingHouseManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== Publishing House Process Management (Lab 6) Started ===");

        PublishingHouseManager manager = new PublishingHouseManager();

        BookOperations book = new Book("Java Architecture", "I. Koltovich", "Computer Science");
        MagazineOperations magazine = new Magazine("Arch Linux Monthly", "L. Torvalds");
        TextbookOperations textbook = new Textbook("Differential Equations", "A. Petrov", "Mathematics");

        manager.registerPublication(book);
        manager.registerPublication(magazine);
        manager.registerPublication(textbook);

        manager.runStandardProductionPipeline(
                book, "CTR-2026-01", 4500.0, "Technical review passed", "Hardcover 70x100/16", 2000
        );
        book.assignIsbn("978-5-00112-345-6");
        book.designCover("Hardcover with embossing", "M. Sokolova");
        book.close();

        magazine.signContract("CTR-2026-02", 1800.0);
        magazine.open();
        magazine.assignIssn("2077-9988");
        magazine.scheduleIssue(12, "December");
        magazine.approveAdvertisingBlock(8);
        magazine.cancel("Sponsor delayed materials");
        magazine.reopen();
        magazine.edit("Updated cover story");
        magazine.typeset("Glossy A4");
        magazine.pay(1800.0);
        magazine.sendToPrint(5000);

        manager.runStandardProductionPipeline(
                textbook, "CTR-2026-03", 6200.0, "Proofreading completed", "B5 Academic", 3500
        );
        textbook.setTargetAudience("2nd Year University Students");
        textbook.attachPracticalTasks(120);
        textbook.approveByMinistry("MIN-EDU-2026/88");
        textbook.close();

        logger.info("=== Portfolio Summary ===");
        for (PrintPublication pub : manager.getPortfolio()) {
            logger.info("  {}", pub);
        }

        logger.info("=== Publishing House Process Management Finished ===");
    }
}

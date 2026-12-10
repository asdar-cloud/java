package com.university.publishing;

import com.university.publishing.interfaces.BookOperations;
import com.university.publishing.interfaces.MagazineOperations;
import com.university.publishing.interfaces.TextbookOperations;
import com.university.publishing.model.Book;
import com.university.publishing.model.Magazine;
import com.university.publishing.model.PublicationStatus;
import com.university.publishing.model.Textbook;
import com.university.publishing.service.PublishingHouseManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PublishingTest {

    @Test
    void testBookFullLifecycleAndSpecializedMethods() {
        BookOperations book = new Book("Clean Code", "R. Martin", "IT");
        assertEquals(PublicationStatus.DRAFT, book.getStatus());

        book.signContract("C-101", 3000.0);
        assertTrue(book.isContractSigned());
        assertEquals(PublicationStatus.CONTRACT_SIGNED, book.getStatus());

        book.assignIsbn("978-0-13-235088-4");
        book.designCover("Hardcover", "Designer A");
        assertEquals("978-0-13-235088-4", book.getIsbn());

        book.open();
        book.edit("Minor fixes");
        book.typeset("A5");
        book.pay(3000.0);
        assertTrue(book.isPaid());

        book.sendToPrint(1500);
        assertEquals(1500, book.getPrintRun());
        assertEquals(PublicationStatus.SENT_TO_PRINT, book.getStatus());

        book.close();
        assertEquals(PublicationStatus.CLOSED, book.getStatus());
    }

    @Test
    void testMagazineCancelReopenAndSpecializedMethods() {
        MagazineOperations magazine = new Magazine("Tech Digest", "Editor X");
        magazine.signContract("C-102", 1200.0);
        magazine.assignIssn("1234-5678");
        magazine.scheduleIssue(7, "July");
        magazine.approveAdvertisingBlock(5);

        assertEquals(7, magazine.getIssueNumber());

        magazine.cancel("Budget freeze");
        assertEquals(PublicationStatus.CANCELLED, magazine.getStatus());

        assertThrows(IllegalStateException.class, () -> magazine.edit("Should fail"));

        magazine.reopen();
        assertEquals(PublicationStatus.OPENED, magazine.getStatus());
        magazine.pay(1200.0);
        magazine.sendToPrint(4000);
        assertEquals(4000, magazine.getPrintRun());
    }

    @Test
    void testTextbookMinistryApprovalAndPipeline() {
        TextbookOperations textbook = new Textbook("Linear Algebra", "Prof. Ivanov", "Math");
        PublishingHouseManager manager = new PublishingHouseManager();
        manager.registerPublication(textbook);

        manager.runStandardProductionPipeline(textbook, "C-103", 5000.0, "Checked", "B5", 1000);
        textbook.approveByMinistry("PROTO-42");
        textbook.attachPracticalTasks(85);
        textbook.setTargetAudience("1st Year");

        assertTrue(textbook.isMinistryApproved());
        assertEquals(PublicationStatus.SENT_TO_PRINT, textbook.getStatus());
        assertEquals(1, manager.getPortfolio().size());
    }

    @Test
    void testValidationAndWorkflowGuards() {
        Book book = new Book("Test", "Author", "Fiction");
        assertThrows(IllegalStateException.class, book::open);

        book.signContract("C-104", 1000.0);
        assertThrows(IllegalStateException.class, () -> book.sendToPrint(500));
        assertThrows(IllegalArgumentException.class, () -> book.pay(500.0));
    }
}

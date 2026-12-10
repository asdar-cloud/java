package com.university.publishing.model;

import com.university.publishing.interfaces.PrintPublication;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class AbstractPublication implements PrintPublication {
    protected static final Logger logger = LogManager.getLogger(AbstractPublication.class);

    private final String title;
    private final String author;
    private PublicationStatus status;
    private String contractNumber;
    private double contractAmount;
    private boolean paid;
    private int printRun;
    private String editorialNotes;
    private String layoutFormat;

    protected AbstractPublication(String title, String author) {
        this.title = (title == null || title.isBlank()) ? "Untitled Publication" : title.trim();
        this.author = (author == null || author.isBlank()) ? "Unknown Author" : author.trim();
        this.status = PublicationStatus.DRAFT;
        this.paid = false;
        this.printRun = 0;
        this.editorialNotes = "";
        this.layoutFormat = "Standard A5";
    }

    @Override
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public PublicationStatus getStatus() {
        return status;
    }

    protected void setStatus(PublicationStatus status) {
        this.status = status;
    }

    @Override
    public void signContract(String contractNumber, double amount) {
        if (status == PublicationStatus.CANCELLED || status == PublicationStatus.CLOSED) {
            logger.error("[{}] Cannot sign contract in status {}.", title, status);
            throw new IllegalStateException("Cannot sign contract for cancelled or closed publication.");
        }
        if (contractNumber == null || contractNumber.isBlank() || amount <= 0) {
            logger.error("[{}] Invalid contract parameters: number='{}', amount={}", title, contractNumber, amount);
            throw new IllegalArgumentException("Invalid contract number or amount.");
        }
        this.contractNumber = contractNumber.trim();
        this.contractAmount = amount;
        this.status = PublicationStatus.CONTRACT_SIGNED;
        logger.info("[{}] Contract '{}' signed for amount {}.", title, this.contractNumber, this.contractAmount);
    }

    @Override
    public boolean isContractSigned() {
        return contractNumber != null;
    }

    @Override
    public String getContractNumber() {
        return contractNumber;
    }

    @Override
    public void open() {
        ensureContractSigned("open");
        ensureNotTerminated("open");
        this.status = PublicationStatus.OPENED;
        logger.info("[{}] Publication opened for production.", title);
    }

    @Override
    public void edit(String editorialNotes) {
        ensureContractSigned("edit");
        ensureNotTerminated("edit");
        this.editorialNotes = (editorialNotes == null) ? "" : editorialNotes.trim();
        this.status = PublicationStatus.EDITING;
        logger.info("[{}] Publication edited. Notes: '{}'", title, this.editorialNotes);
    }

    @Override
    public void typeset(String layoutFormat) {
        ensureContractSigned("typeset");
        ensureNotTerminated("typeset");
        if (layoutFormat != null && layoutFormat.isBlank() == false) {
            this.layoutFormat = layoutFormat.trim();
        }
        this.status = PublicationStatus.TYPESETTING;
        logger.info("[{}] Publication typeset in format '{}'.", title, this.layoutFormat);
    }

    @Override
    public void pay(double paymentAmount) {
        ensureContractSigned("pay");
        if (status == PublicationStatus.CANCELLED) {
            logger.error("[{}] Cannot pay for cancelled publication.", title);
            throw new IllegalStateException("Cannot pay for cancelled publication.");
        }
        if (paymentAmount < contractAmount) {
            logger.warn("[{}] Partial payment ({}) is less than contract amount ({}).", title, paymentAmount, contractAmount);
            throw new IllegalArgumentException("Payment amount is less than contract amount.");
        }
        this.paid = true;
        this.status = PublicationStatus.PAID;
        logger.info("[{}] Publication paid in full ({}).", title, paymentAmount);
    }

    @Override
    public boolean isPaid() {
        return paid;
    }

    @Override
    public double getContractAmount() {
        return contractAmount;
    }

    @Override
    public void sendToPrint(int copies) {
        ensureContractSigned("sendToPrint");
        ensureNotTerminated("sendToPrint");
        if (paid == false) {
            logger.error("[{}] Cannot send to print before payment.", title);
            throw new IllegalStateException("Publication must be paid before printing.");
        }
        if (copies <= 0) {
            logger.error("[{}] Invalid print run copies: {}", title, copies);
            throw new IllegalArgumentException("Copies count must be positive.");
        }
        this.printRun = copies;
        this.status = PublicationStatus.SENT_TO_PRINT;
        logger.info("[{}] Sent to print. Print run: {} copies.", title, copies);
    }

    @Override
    public int getPrintRun() {
        return printRun;
    }

    @Override
    public void cancel(String reason) {
        if (status == PublicationStatus.CLOSED) {
            logger.error("[{}] Cannot cancel already closed publication.", title);
            throw new IllegalStateException("Closed publication cannot be cancelled.");
        }
        this.status = PublicationStatus.CANCELLED;
        logger.warn("[{}] Publication cancelled. Reason: {}", title, reason);
    }

    @Override
    public void reopen() {
        if (status != PublicationStatus.CANCELLED && status != PublicationStatus.CLOSED) {
            logger.warn("[{}] Reopen called in active status {}. Setting to OPENED.", title, status);
        }
        this.status = PublicationStatus.OPENED;
        logger.info("[{}] Publication reopened.", title);
    }

    @Override
    public void close() {
        if (status == PublicationStatus.CLOSED) {
            logger.debug("[{}] Publication is already closed.", title);
            return;
        }
        this.status = PublicationStatus.CLOSED;
        logger.info("[{}] Publication closed.", title);
    }

    protected void ensureContractSigned(String action) {
        if (isContractSigned() == false) {
            logger.error("[{}] Action '{}' denied: contract is not signed.", title, action);
            throw new IllegalStateException("Contract must be signed before action: " + action);
        }
    }

    protected void ensureNotTerminated(String action) {
        if (status == PublicationStatus.CANCELLED || status == PublicationStatus.CLOSED) {
            logger.error("[{}] Action '{}' denied: publication is {}.", title, action, status);
            throw new IllegalStateException("Action not allowed when publication is " + status);
        }
    }

    @Override
    public String toString() {
        return String.format("%s{title='%s', author='%s', status=%s, contract='%s', paid=%b, printRun=%d}",
                getClass().getSimpleName(), title, author, status, contractNumber, paid, printRun);
    }
}

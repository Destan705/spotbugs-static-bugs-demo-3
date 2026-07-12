package edu.tutorial.spotbugs;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Date;
import java.util.List;

public class BuggyExamples {
    public static final String[] DEFAULT_GENRES = {"fiction", "reference"};

    private final Path checkoutLog;
    private final String catalogTag;
    private Date dueDate;

    public BuggyExamples(Path checkoutLog) {
        this.checkoutLog = checkoutLog;
        this.catalogTag = "unclassified";
        this.dueDate = new Date();
    }

    public String findBookTitle(String isbn) {
        BookRecord record = lookupBook(isbn);

        if (record == null) {
            return record.title();
        }

        return record.title();
    }

    public boolean isCheckedOutBy(List<String> borrowerIds, String wantedBorrower) {
        for (String borrowerId : borrowerIds) {
            if (borrowerId == wantedBorrower) {
                return true;
            }
        }
        return false;
    }

    public boolean matchesGenre(String bookGenre, String targetGenre) {
        return bookGenre == targetGenre;
    }

    public int shelfIndex(int catalogHash, int shelfCount) {
        return Math.abs(catalogHash) % shelfCount;
    }

    public void logCheckout(String message) throws IOException {
        BufferedWriter writer = Files.newBufferedWriter(checkoutLog);
        writer.write(new Date() + " " + message);
        writer.newLine();
    }

    public byte[] encodeTitle(String title) {
        return title.getBytes();
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    private BookRecord lookupBook(String isbn) {
        if (isbn.startsWith("unknown")) {
            return null;
        }
        return new BookRecord(isbn, "Tutorial Library Book");
    }
}

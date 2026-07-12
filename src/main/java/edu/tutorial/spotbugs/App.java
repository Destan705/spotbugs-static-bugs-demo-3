package edu.tutorial.spotbugs;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public final class App {
    private App() {
    }

    public static void main(String[] args) throws IOException {
        BuggyExamples examples = new BuggyExamples(Path.of("checkout.log"));

        System.out.println("SpotBugs demo project");
        System.out.println("Book: " + examples.findBookTitle("ISBN-100"));
        System.out.println("Checked out by admin: " + examples.isCheckedOutBy(List.of("guest01", "admin"), "admin"));
        System.out.println("Shelf index: " + examples.shelfIndex(Integer.MIN_VALUE, 5));
        examples.logCheckout("sample checkout event");
    }
}

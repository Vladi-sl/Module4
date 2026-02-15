import java.util.Scanner;

interface Document {
    void open();
}

class Report implements Document {
    public void open() {
        System.out.println("Открыл отчет");
    }
}

class Resume implements Document {
    public void open() {
        System.out.println("Открыл резюме");
    }
}

class Letter implements Document {
    public void open() {
        System.out.println("Открыл письмо");
    }
}

class Invoice implements Document {
    public void open() {
        System.out.println("Открыл счет");
    }
}

abstract class DocumentCreator {
    abstract Document createDocument();
}

class ReportCreator extends DocumentCreator {
    Document createDocument() {
        return new Report();
    }
}

class ResumeCreator extends DocumentCreator {
    Document createDocument() {
        return new Resume();
    }
}

class LetterCreator extends DocumentCreator {
    Document createDocument() {
        return new Letter();
    }
}

class InvoiceCreator extends DocumentCreator {
    Document createDocument() {
        return new Invoice();
    }
}

public class practic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1 - Report");
        System.out.println("2 - Resume");
        System.out.println("3 - Letter");
        System.out.println("4 - Invoice");

        int choice = sc.nextInt();

        DocumentCreator creator = null;

        if (choice == 1) creator = new ReportCreator();
        else if (choice == 2) creator = new ResumeCreator();
        else if (choice == 3) creator = new LetterCreator();
        else if (choice == 4) creator = new InvoiceCreator();
        else {
            System.out.println("Ошибка");
            return;
        }

        Document doc = creator.createDocument();
        doc.open();
    }
}

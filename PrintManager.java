class Document {

    String text;

    Document(String text) {
        this.text = text;
    }

  
    void sendToPrinter(Printer p) {
        p.printDocument(this);
    }
}

class Printer {

    void printDocument(Document doc) {
        System.out.println("Printing: " + doc.text);
    }
}


public class PrintManager {
    public static void main(String[] args) {

        Document d1 = new Document("Hello Java!");
        Printer printer = new Printer();

        d1.sendToPrinter(printer);
    }
}
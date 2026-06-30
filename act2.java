class Book {
    private String title;
    private double price;

    public Book(String bookTitle, double bookPrice) {
        title = bookTitle;
        price = bookPrice;
    }

    public String getTitle() {
        return title;
    }

    public String getBookInfo() {
        return title + "_" + price;
    }
}

class Textbook extends Book {
    private int edition;

    public Textbook(String title, double price, int edition) {
        super(title, price);
        this.edition = edition;
    }

    @Override
    public String getBookInfo() {
        return super.getBookInfo() + "_" + edition;
    }

    public boolean canSubstituteFor(Textbook other) {
        return getTitle().equals(other.getTitle()) &&
               edition >= other.edition;
    }
}

public class act2 {
    public static void main(String[] args) {
        Textbook b1 = new Textbook("MATHS", 500.0, 5);
        Textbook b2 = new Textbook("SCIENCE", 450.0, 6);
        Textbook b3 = new Textbook("AI", 350.0, 1);

        System.out.println(b1.getBookInfo());
        System.out.println(b2.getBookInfo());
        System.out.println(b3.getBookInfo());

        System.out.println(b1.canSubstituteFor(b2));
        System.out.println(b2.canSubstituteFor(b1));
        System.out.println(b1.canSubstituteFor(b3));
    }
}
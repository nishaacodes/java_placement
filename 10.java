class Report {

    String title, author, format;
    int pages;
    boolean colour;

    // A. Telescoping constructors
    Report(String title) {
        this(title, "Unknown", 1, "PDF", false);
    }

    Report(String title, String author) {
        this(title, author, 1, "PDF", false);
    }

    Report(String title, String author, int pages) {
        this(title, author, pages, "PDF", false);
    }

    Report(String title, String author, int pages,
           String format, boolean colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    // B. Static factory methods
    static Report quick(String title) {
        return new Report(title);
    }

    static Report full(String title, String author, int pages) {
        return new Report(title, author, pages);
    }

    // C. Builder pattern
    static class Builder {
        String title, author = "Unknown", format = "PDF";
        int pages = 1;
        boolean colour = false;

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(boolean colour) {
            this.colour = colour;
            return this;
        }

        Report build() {
            return new Report(title, author, pages,
                    format, colour);
        }
    }

    void display() {
        System.out.println(title + " " + author + " " +
                pages + " " + format + " " + colour);
    }

    public static void main(String[] args) {

        Report r1 = new Report("Java Report");
        Report r2 = Report.quick("Java Report");
        Report r3 = Report.full("Java Report", "Nisha", 20);

        Report r4 = new Builder("Java Report")
                .author("Nisha")
                .pages(20)
                .format("PDF")
                .colour(true)
                .build();

        r1.display();
        r2.display();
        r3.display();
        r4.display();
    }
}

/*
I would choose the Builder pattern when there are many
optional fields because it improves readability and avoids
creating too many overloaded constructors.
*/












class SafeMath {

    static long add(int a, int b) {
        return (long) a + b;
    }

    static long multiply(int a, int b) {
        return (long) a * b;
    }

    static byte toByte(int value) {
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException("Byte overflow: " + value);
        }
        return (byte) value;
    }

    public static void main(String[] args) {
        System.out.println("Addition: " +
                add(Integer.MAX_VALUE, 1));

        System.out.println("Multiplication: " +
                multiply(100000, 100000));

        try {
            System.out.println(toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}















class Vehicle {

    Vehicle() {
        System.out.println("Vehicle constructor");
        describe();
    }

    Vehicle(String name) {
        System.out.println("Vehicle: " + name);
        describe();
    }

    {
        System.out.println("Vehicle instance block");
    }

    static {
        System.out.println("Vehicle static block");
    }

    void describe() {
        System.out.println("Vehicle description");
    }
}

class Car extends Vehicle {

    int wheels = 4;

    static {
        System.out.println("Car static block");
    }

    {
        System.out.println("Car instance block");
    }

    Car() {
        this(4);
        System.out.println("Car no-arg constructor");
    }

    Car(int wheels) {
        super("Generic");
        this.wheels = wheels;
        System.out.println("Car parameterized constructor");
    }

    @Override
    void describe() {
        System.out.println("Car wheels: " + wheels);
    }

    public static void main(String[] args) {
        new Car();
        System.out.println("Second object");
        new Car();
    }
}








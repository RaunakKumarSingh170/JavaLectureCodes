class Laptop {
    String brand;
    int RAM;
    double price;

    Laptop(String brand, int RAM, double price) {
        this.brand = brand;
        this.RAM = RAM;
        this.price = price;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + RAM + " GB");
        System.out.println("Price: ₹" + price);
        System.out.println();
    }
}

class pdfQn {
    public static void main(String[] args) {
        Laptop l1 = new Laptop("Asus", 16, 50000);
        Laptop l2 = new Laptop("HP", 8, 100000);

        l1.display();
        l2.display();
    }
}

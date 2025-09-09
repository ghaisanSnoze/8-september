public class classBook {
    private String title;
    private int year;
    private double price;

    public classBook(String title, int year, double price) {
        this.title = title;
        this.year = year;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public void print() {
        System.out.println("Title : " + title);
        System.out.println("Year  : " + year);
        System.out.println("Price : " + price);
    }

    public static void main(String[] args) {
        classBook b1 = new classBook("Pemrograman Java", 2023, 150000);
        b1.print();

        b1.setPrice(175000);
        System.out.println("\nSetelah update harga:");
        b1.print();
    }
}

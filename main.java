public class main {
    public static void main(String[] args) {
        EBook ebook1 = new ProxyEBook("DesignPatterns.pdf");
        EBook ebook2 = new ProxyEBook("DataStructures.pdf");
        EBook ebook3 = new ProxyEBook("OperatingSystems.pdf");

        System.out.println("\nStudents accessing ebooks...\n");

        ebook1.display();  
        ebook2.display();

        ebook1.display();  
        ebook3.display();
    }
}

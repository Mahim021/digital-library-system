public class ProxyEBook implements EBook {
    private String fileName;
    private RealEBook realEBook; 

    public ProxyEBook(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {
        if (realEBook == null) {   
            realEBook = new RealEBook(fileName);
        }
        realEBook.display();
    }
}

public class RealEBook implements EBook {
    private String fileName;

    public RealEBook(String fileName) {
        this.fileName = fileName;
        loadFromDisk(fileName); // load immediately
    }

    private void loadFromDisk(String fileName) {
        System.out.println("Loading eBook from disk: " + fileName);
    }

    @Override
    public void display() {
        System.out.println("Displaying eBook: " + fileName);
    }
}

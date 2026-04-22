public class FileA {
    public static void main(String[] args) {
        // Create an instance of FileB to "connect" to it
        FileB connector = new FileB();
        connector.sayHello(); 
    }
}
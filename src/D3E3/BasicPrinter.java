package D3E3;

public class BasicPrinter implements IPrinter{
    @Override
    public void print(String content) {
        System.out.println("Printing: " + content);
    }
}

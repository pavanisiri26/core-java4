package lambdaexpression;

@FunctionalInterface
interface Message1 {
    void show();
}

public class Functionalinterface1 {
    public static void main(String[] args) {
    Message1 m = () -> {
            System.out.println("I am Siri");
        };
        m.show();
    }
}
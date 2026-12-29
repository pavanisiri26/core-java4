package lambdaexpression;
import java.util.function.Consumer;
public class Consumerfninterface {
	public static void main(String[] args) {
		Consumer<String> s= name -> System.out.println("Student: " + name);
	     s.accept("Siri");
	}
}

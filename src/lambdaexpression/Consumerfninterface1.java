package lambdaexpression;
import java.util.function.Consumer;
public class Consumerfninterface1 {
	public static void main(String[] args) {
		Consumer<String> s= name -> System.out.println("Student " + name);
		s.accept("Siri");
		Consumer<Integer> m= marks -> System.out.println("Marks: " + marks);
		m.accept(96);
	}
}

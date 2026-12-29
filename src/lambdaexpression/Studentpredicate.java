package lambdaexpression;
import java.util.function.Predicate;
public class Studentpredicate {
	public static void main(String[] args) {
		Predicate<Integer> result = marks -> marks >= 40;
		System.out.println("Student 1 " + result.test(30));
		System.out.println("Student 2 " + result.test(96));
	}
}

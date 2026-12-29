package lambdaexpression;
interface calculator{
	int add(int a, int b);
}
public class Lambdaa {
	public static void main(String[] args) {
		calculator c=(a,b)->{
			return a+b;
		};
		System.out.println(c.add(100, 100));
	}
}

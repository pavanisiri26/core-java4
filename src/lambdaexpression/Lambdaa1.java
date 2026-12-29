package lambdaexpression;


interface Calculator1{
	int multiply(int a, int b);
}
public class Lambdaa1{
	public static void main(String[] args) {
		Calculator1 c=(a,b) -> a*b;
		System.out.println(c.multiply(10, 20));
		
	}
	
}

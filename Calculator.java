public class Calculator {
	public int add (int x, int y)  { //addition
		return x+y;
	}
	public int multiply(int x, int y)  {  //multiplication
		return x*y;
	}
	public int square(int x) {  //square the integer
		return x*x;
	}
	public static void main(String[] args)  {
		Calculator calc = new Calculator();
		//first question
		int first_multiplication = calc.multiply(3,4);
		int second_multiplication = calc.multiply(5,7);
		int first_addition = calc.add(first_multiplication,second_multiplication);
		int first_square = calc.square(first_addition);
		//second question
		int ft_addition = calc.add(4,7);
		int ft_square = calc.square(ft_addition);
		int sd_addition = calc.add(8,3);
		int sd_square = calc.square(sd_addition);
		int td_addition = calc.add(ft_square,sd_square);
		System.out.print("Answer of first question : " + first_square);
		System.out.println();
		System.out.print("Answer of second question : " + td_addition);
	}
}
		
		
          			
	
	
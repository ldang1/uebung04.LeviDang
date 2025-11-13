package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		float celsiusFloat = 14.2f ;
		float fahrenheitFloat = 10.123f ;
		double celsiusDouble = 14.2;
		double fahrenheitDouble = 27.00;
		
		fahrenheitFloat = celsiusFloat * 9.0f/5.0f + 32;
		
		fahrenheitDouble = celsiusDouble * 9.0/5.0 + 32;
		
		System.out.println("Grad CelsiusFloat :" + celsiusFloat);
		System.out.println("Grad FahrenheitFloat :" + fahrenheitFloat);
		
		System.out.println("Grad CelsiusDouble :" + celsiusDouble);
		System.out.println("Grad FahrenheitDouble :" + fahrenheitDouble);
			
		
	}

}

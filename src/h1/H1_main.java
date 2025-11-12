package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int zone = 3 ;
		double price ;
		
		switch (zone) {
		 case 1: 
			 price = 2.00 ;
			 break;
			 
		 case 2:
			 price = 2.35 ;
			 break;
			 
		 case 3, 4: 
			 price = 2.50 ;
			 break;
			 
		 case 5: 
			 price = 2.70 ;
			 break;
			 
		 default:
			 price = 4.00 ;
			 break; 
		} 
	
	    System.out.print("Sie befahren Zone "+ zone);
	    System.out.println(". ");
	    System.out.print("Der Preis liegt bei "+price);
	    System.out.print(" Euro");
		
	}

}

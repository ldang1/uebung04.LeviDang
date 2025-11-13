package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean x,y = true ;
		boolean a,b,c = false ;
		int input = 1 ;
		
		if (input == 10 || input == 11) {
            x = true;
        } else {
            x = false;
        }
		
		if (input == 11 || input == 1) {
            y = true;
        } else {
            y = false;
        }
		
		boolean E1 = x;
        boolean E2 = y;
        boolean E3 = (x != y);
		
        if (E1 && E2) {
            a = true;
        } else {
            a = false;
        }
        
        if (E1 || E3) {
            b = true;
        } else {
            b = false;
        }
        
        if (x && y) {
            c = false;
        } else if (x && !y) {
            c = true;
        } else if (!x && y) {
            c = false;
        } else { // !x && !y
            c = true;
        }
		
        System.out.println("input = " + input);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
		
		
	}

}

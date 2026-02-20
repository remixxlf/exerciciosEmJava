package main;

public class  verificaPrimo {

	
public static void verificaPrimo(int a  ) {
	
	boolean ePrimo=true;
	for ( int i=2;i<a;i++) {
		
		if (a % i==0 ) {
			ePrimo = false;
			break;
		}
	}
	if (ePrimo==true) {
		System.out.println("é primo");
	}else{
		System.out.println("nao é primo");
	}
	
	
	
}
}

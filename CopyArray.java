package main;

public class CopyArray {

	public static void main(String[] args) {
		String cafeOrigem [] = {"Expresso", "Latte", "Cappuccino"};
		String cafeDestino [] = new String [3];
		
		System.arraycopy(cafeOrigem, 0, cafeDestino, 0, 3);
		
		cafeDestino[0]= "Mocha";
		
		for ( String cafe : cafeDestino) {
			System.out.println(cafe);
		}

}
	
}


package main;

public class Arrays {

	public static void main(String[] args) {
	
	double [] notas = { 7.5, 8.0, 9.5 , 6.0};
	double soma = 0;
	for (double nota : notas ) {
		soma = soma + nota;
	}
	var media = soma / notas.length;
	System.out.println(media);
	}

}

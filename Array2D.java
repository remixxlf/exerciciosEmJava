package main;

public class Array2D {

    public static void main(String[] args) {
        
        int [][] anArray = {
            { 6, 7 },
            { 1, 2, 3, 4, 5 }
        };
        
        for (int i=0;i < anArray.length;i++) {
        	for( int j = 0 ; j < anArray[i].length; j++) {
        		
        		
        		var numeroAtual = anArray [i][j];
        		System.out.print(numeroAtual + " - ");
        		
        		
        		switch (numeroAtual) {
                case 1:
                    System.out.println("Segunda-feira");
                    break; 
                case 2:
                    System.out.println("Terça-feira");
                    break;
                case 3:
                    System.out.println("Quarta-feira");
                    break;
                case 4:
                    System.out.println("Quinta-feira");
                    break;
                case 5:
                    System.out.println("Sexta-feira");
                    break;
                case 6:
                    System.out.println("Sábado");
                    break;
                case 7:
                    System.out.println("Domingo");
                    break;
                default:
                    System.out.println("Dia inválido"); 
        	}
        }
    }
}
    }
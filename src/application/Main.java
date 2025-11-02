package application;

import java.util.Scanner;

import Pilha.Pilha;
import estacionamento.Carro;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String choice = null;
        Scanner scan = new Scanner(System.in);
		
		Pilha estacionamento = new Pilha();
		Carro carro;	
		int placa;

        do {
    		Menu();
        	choice = scan.nextLine();
			switch (choice) {
            
            case "E":
            	System.out.print("Digite a placa do carro: ");
            	placa = scan.nextInt();
            	scan.nextLine();
            	carro = new Carro(placa, 0);
            	estacionamento.estacionar(carro);
            	System.out.println("");
            	break;
            	
            case "S":
            	System.out.print("Digite a placa do carro que vai sair: ");
            	placa = scan.nextInt();
            	scan.nextLine();
            	estacionamento.desempilharMeio(placa);
            	break;
            	
            case "L":
            	estacionamento.exibirPilha();
            	break;
            
            } 
                        	
            
        } while (!choice.equals("Q"));
		
		System.out.print("\nObrigado pela preferência :)");
		
		scan.close();
		
		
	}

	public static void Menu() {
		System.out.println("*****************************************");
		System.out.println("*         PARE AQUI, GOIANÉSIA!         *");
		System.out.println("*****************************************");
		System.out.println("**** E  - Estacionar                 ****");
		System.out.println("**** S  - Tirar Carro                ****");
		System.out.println("**** L  - Mostrar Estacionamento     ****");
		System.out.println("**** Q  - Sair                       ****");
		System.out.print(  "*****************************************");
    	System.out.print("\nDigite uma opção: ");
	}
	
}

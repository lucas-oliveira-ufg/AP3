package Pilha;

import estacionamento.Carro;

public class No {

    Carro carro;
    No proximo;

    // Construtor para criar um novo nó
    No(Carro carro) {
        this.carro = carro;
        this.proximo = null; // Por padrão, aponta para nulo
    }
	
}

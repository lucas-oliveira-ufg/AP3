package Pilha;

import estacionamento.Carro;

public class Pilha {
	
	private No topo; // O topo da pilha é o primeiro nó da lista
	private int tamMax = 9;
	private int tamAtual = 0;

    // Construtor da Pilha
    public Pilha() {
        this.topo = null; // Inicializa a pilha como vazia
    }

    // Método para empilhar (adicionar um elemento)
    public void estacionar(Carro carro) {
    	if(tamAtual <= tamMax) {
    		No novoNo = new No(carro);
            novoNo.proximo = this.topo; // O novo nó aponta para o antigo topo
            this.topo = novoNo;      // O novo nó se torna o topo
            tamAtual += 1;
            System.out.println("Há vaga para esse carro!");
    	} else
    		System.out.println("NÃO há vagas para esse carro!\n");
        
    }
    
    public void empilhar(Carro carro) {
    	if(tamAtual <= tamMax) {
    		No novoNo = new No(carro);
            novoNo.proximo = this.topo; // O novo nó aponta para o antigo topo
            this.topo = novoNo;      // O novo nó se torna o topo
            tamAtual += 1;
    	} else
    		System.out.println("NÃO há vagas para esse carro!\n");
        
    }

    // Método para desempilhar (remover um elemento)
    public Carro desempilharMeio(int placa) {
    	
    	Pilha estacionamentoAux = new Pilha();
    	Carro carroRemovido = new Carro();
    	
        if (estahVazia()) {
            System.out.println("Estacionamento está vazio");
            return null; // Retorna um valor de erro ou lança uma exceção
        }

        No atual = this.topo;
        while(atual.carro.placa != placa) {
        	atual.carro.manobras += 1;
        	estacionamentoAux.empilhar(atual.carro);
        	Carro carAux = this.topo.carro; // Armazena o valor do topo
            this.topo = this.topo.proximo;
        	atual = atual.proximo;
        }
        
        carroRemovido = this.topo.carro;
        this.topo = this.topo.proximo;
        
        while(!estacionamentoAux.estahVazia()) {
        	
        	Carro carroAux = estacionamentoAux.desempilhar();
    		No novoNode = new No(carroAux);
            novoNode.proximo = this.topo; // O novo nó aponta para o antigo topo
            this.topo = novoNode;      // O novo nó se torna o topo
        	
        }
        
        tamAtual -= 1;
        System.out.println("Esse carro foi manobrado " + carroRemovido.manobras + " vez(es).\n");
        return carroRemovido;
    }
    
    public Carro desempilhar() {
        if (estahVazia()) {
            System.out.println("Estacionamento está vazio");
            return null; // Retorna um valor de erro ou lança uma exceção
        }
        Carro valorRemovido = this.topo.carro; // Armazena o valor do topo
        this.topo = this.topo.proximo;       // O próximo nó se torna o novo topo
        return valorRemovido;
    }

    // Método para espiar (ver o topo sem remover)
    public Carro verTopo() {
        if (estahVazia()) {
            System.out.println("Estacionamento está vazio");
            return null;
        }
        return this.topo.carro;
    }

    // Método para verificar se a pilha está vazia
    public boolean estahVazia() {
        return this.topo == null; // Se topo é nulo, a pilha está vazia
    }
    


    // Método para exibir todos os elementos da pilha (para demonstração)
    public void exibirPilha() {
        if (estahVazia()) {
            System.out.println("Estacionamento está vazio.");
            return;
        }
        System.out.print("\n*** Estacionamento ***\n ");
        No atual = this.topo;
        while (atual != null) {
            System.out.print(atual.carro.toString() + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }

}

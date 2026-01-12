// Esta é a classe principal que contém o método 'main'.
// Ela serve como o ponto de entrada e o "motor" do nosso programa.
// É aqui que criamos a lista ligada e a testamos.
public class Main {

    // O método 'main' é o primeiro a ser executado pela JVM (Máquina Virtual Java).
    public static void main(String[] args) {

        // 1. Instanciação:
        // Criamos um novo objeto da nossa classe 'listaLigada'.
        // Pense nisso como criar uma nova lista em branco.
        listaLigada minhaLista = new listaLigada();

        // 2. Adição de elementos:
        // Chamamos o método 'adicionar' para inserir três nós na lista.
        minhaLista.adicionar(10);
        minhaLista.adicionar(20);
        minhaLista.adicionar(30);

        // 3. Impressão inicial:
        // Chamamos o método 'imprimir' para visualizar o estado atual da lista.
        // Espera-se a saída: "Lista: 10 -> 20 -> 30 -> null"
        System.out.println("--- Testando Adição e Impressão ---");
        minhaLista.imprimir();

        // 4. Teste de busca:
        // Chamamos 'buscar' para verificar se o valor 20 existe na lista.
        // O método 'buscar' também imprime se encontrou ou não o nó.
        System.out.println("\n--- Testando Busca ---");
        boolean encontrado = minhaLista.buscar(20);
        System.out.println("Resultado da busca: " + encontrado); // Saída: true

        // 5. Teste de contagem:
        // Chamamos 'contarNo' para saber quantos elementos há na lista.
        System.out.println("\n--- Testando Contagem ---");
        int quantidade = minhaLista.contarNo();
        System.out.println("Quantidade de nós na lista: " + quantidade); // Saída: 3

        // 6. Teste de remoção no início:
        // Chamamos 'removerDoInicio' para tirar o primeiro nó (o 10).
        System.out.println("\n--- Testando Remoção do Início ---");
        minhaLista.removerDoInicio();

        // Imprimimos e contamos novamente para ver a lista atualizada.
        minhaLista.imprimir(); // Espera-se: "Lista: 20 -> 30 -> null"
        quantidade = minhaLista.contarNo();
        System.out.println("Quantidade de nós na lista: " + quantidade); // Saída: 2

        // 7. Teste de remoção no final:
        // Chamamos 'removerDoFim' para tirar o último nó (o 30).
        System.out.println("\n--- Testando Remoção do Fim ---");
        minhaLista.removerDoFim();

        // Imprimimos e contamos uma última vez para ver a lista final.
        minhaLista.imprimir(); // Espera-se: "Lista: 20 -> null"
        quantidade = minhaLista.contarNo();
        System.out.println("Quantidade de nós na lista: " + quantidade); // Saída: 1
    }
}
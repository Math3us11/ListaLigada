// Esta classe representa a nossa Lista Ligada,
// uma coleção de elementos (nós) conectados sequencialmente.
public class listaLigada {
    // A 'cabeça' (head) é a referência para o primeiro nó da lista.
    // É o ponto de partida para todas as operações de navegação.
    No cabeca;

    // Construtor da lista.
    public listaLigada() {
        // Quando a lista é criada, ela está vazia.
        // Então a cabeça aponta para 'null'.
        this.cabeca = null;
    }

    // --- Métodos de Manipulação da Lista ---

    // Método para adicionar um novo nó no final da lista.
    // Ele recebe o dado que será armazenado no novo nó.
    public void adicionar(int novoDado) {
        // 1. Cria um novo nó com o dado fornecido.
        // Este novo nó é o que será adicionado no final.
        No novoNo = new No(novoDado);

        // 2. Verifica se a lista está vazia.
        // Se a cabeça é 'null', significa que não há nós na lista.
        if (cabeca == null) {
            // Neste caso, o novo nó se torna o primeiro (e único) da lista.
            cabeca = novoNo;
            return; // Sai do método após adicionar.
        }

        // 3. Se a lista não estiver vazia, precisamos encontrar o último nó.
        // Começamos a partir da cabeça.
        No noAtual = cabeca;
        // Percorre a lista até que o 'próximo' do nó atual seja 'null',
        // o que indica que 'noAtual' é o último nó.
        while (noAtual.proximo != null) {
            noAtual = noAtual.proximo;
        }

        // 4. Quando o loop termina, 'noAtual' é o último nó.
        // Agora, o último nó da lista passa a apontar para o 'novoNo'.
        // Assim, o 'novoNo' é adicionado ao final da sequência.
        noAtual.proximo = novoNo;
    }

    // Método que conta e retorna o número total de nós na lista.
    public int contarNo() {
        // Variável para armazenar a contagem, começando em zero.
        int contador = 0;
        // Ponto de partida para percorrer a lista.
        No noAtual = cabeca;

        // Loop que continua enquanto houver nós para visitar.
        // O loop para quando 'noAtual' se torna 'null' (o final da lista).
        while (noAtual != null) {
            // Incrementa o contador para cada nó que visitamos.
            contador++;
            // Move para o próximo nó.
            noAtual = noAtual.proximo;
        }

        // Retorna o valor final do contador.
        return contador;
    }

    // Método para remover o primeiro nó da lista.
    public void removerDoInicio() {
        // Verifica se a lista já está vazia.
        if (cabeca == null) {
            System.out.println("Lista vazia. Não há nada para remover.");
            return;
        }

        // Pega o nó que está prestes a ser removido (o primeiro da lista).
        No noParaRemover = cabeca;
        // A nova cabeça da lista se torna o segundo nó.
        // É a única mudança necessária para "remover" o primeiro nó.
        cabeca = cabeca.proximo;

        // Limpa a referência do nó removido para evitar problemas
        // e permitir que o garbage collector do Java o apague.
        noParaRemover.proximo = null;
    }

    // Método para remover o último nó da lista.
    public void removerDoFim() {
        // Caso 1: A lista está vazia.
        if (cabeca == null) {
            System.out.println("Lista vazia. Não há nada para remover.");
            return;
        }

        // Caso 2: A lista tem apenas um nó.
        if (cabeca.proximo == null) {
            // Se o único nó da lista for a cabeça, a lista se torna vazia.
            cabeca = null;
            return;
        }

        // Caso 3: A lista tem dois ou mais nós.
        // Começa a percorrer a partir da cabeça.
        No noAtual = cabeca;
        // Percorre até que o próximo do próximo nó seja 'null'.
        // Isso garante que 'noAtual' será o penúltimo nó da lista.
        while (noAtual.proximo.proximo != null) {
            noAtual = noAtual.proximo;
        }

        // Agora, 'noAtual' é o penúltimo nó.
        // Para remover o último, fazemos o penúltimo apontar para 'null'.
        // Isso desconecta o último nó da lista.
        noAtual.proximo = null;
    }

    // Método para buscar um nó com um dado específico.
    // Retorna 'true' se o dado for encontrado, e 'false' caso contrário.
    public boolean buscar(int dadoParaBuscar) {
        // Inicia a busca a partir do primeiro nó.
        No noAtual = cabeca;

        // Percorre a lista até que 'noAtual' se torne 'null'.
        while (noAtual != null) {
            // Se o dado do nó atual for o que estamos procurando...
            if (noAtual.dado == dadoParaBuscar) {
                System.out.println("Nó com o dado " + dadoParaBuscar + " encontrado!");
                return true; // Retorna true e encerra a busca.
            }
            // Move para o próximo nó para continuar a busca.
            noAtual = noAtual.proximo;
        }

        // Se o loop terminou e não encontramos o dado, ele não está na lista.
        System.out.println("Nó com o dado " + dadoParaBuscar + " não encontrado na lista.");
        return false;
    }

    // Método para imprimir todos os dados da lista.
    public void imprimir() {
        // Se a lista estiver vazia...
        if (cabeca == null) {
            System.out.println("A lista está vazia.");
            return;
        }

        // Inicia a navegação a partir do primeiro nó.
        No noAtual = cabeca;
        System.out.print("Lista: ");
        // Percorre a lista até o final.
        while (noAtual != null) {
            // Imprime o dado do nó atual.
            System.out.print(noAtual.dado + " -> ");
            // Move para o próximo nó.
            noAtual = noAtual.proximo;
        }
        // Indica o final da lista.
        System.out.println("null");
    }
}
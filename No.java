// Esta classe é a "peça" fundamental da nossa Lista Ligada.
// Cada objeto 'No' representa um único elemento na sequência.
public class No {
    // 1. O 'dado':
    // Este campo armazena a informação real que você quer guardar.
    // No nosso exemplo, é um número inteiro, mas poderia ser qualquer tipo de
    // objeto (String, Pessoa, etc.).
    int dado;

    // 2. O 'proximo' (link ou referência):
    // Este campo é a "ponte" ou "elo" que conecta um nó ao próximo.
    // Ele armazena o endereço de memória do próximo 'No' na lista.
    // É o que faz a lista ser "ligada" em vez de contígua.
    No proximo;

    // --- Construtor do Nó ---
    // O construtor é chamado sempre que criamos um novo nó.
    // Ele recebe o dado que o nó irá armazenar.
    public No(int dado) {
        // Atribui o dado passado como argumento ao campo 'dado' do objeto.
        this.dado = dado;

        // Inicialmente, quando um novo nó é criado, ele não aponta para mais ninguém.
        // A referência 'proximo' é definida como 'null'.
        // É a responsabilidade da classe 'ListaLigada' conectar este novo nó aos
        // outros.
        this.proximo = null;
    }
}
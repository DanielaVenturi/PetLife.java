// Classe que representa os cachorros cadastrados no sistema.
// Herda os atributos e métodos de Animal e implementa seu próprio som.
public class Cachorro extends Animal {

    public Cachorro(int id, String nome, String raca, int idade) {
        super(id, nome, "Cachorro", raca, idade);
    }

    @Override
    public String emitirSom() {
        return "Au au!";
    }
}

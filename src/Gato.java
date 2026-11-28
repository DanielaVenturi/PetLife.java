// Classe que representa os gatos cadastrados no sistema.
// Herda os atributos e métodos de Animal e implementa seu próprio som.
public class Gato extends Animal {

    public Gato(int id, String nome, String raca, int idade) {
        super(id, nome, "Gato", raca, idade);
    }

    @Override
    public String emitirSom() {
        return "Miau!";
    }
}

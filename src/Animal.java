// Classe abstrata que representa um animal.
// Guarda as informações principais e os cuidados de cada animal.
// Serve como classe base para Cachorro e Gato.
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public abstract class Animal implements Identificavel, Serializable {

    private int id;
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private List<Cuidado> cuidados = new ArrayList<>();

    public Animal(int id, String nome, String especie, String raca, int idade) {
        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdade() {
        return idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }


    @Override
    public String toString() {
        return "ID: " + id +
                "\nNome: " + nome +
                "\nEspécie: " + especie +
                "\nRaça: " + raca +
                "\nIdade: " + idade + " anos";
    }
    public abstract String emitirSom();
    public void adicionarCuidado(Cuidado cuidado) {
        cuidados.add(cuidado);
    }

    public List<Cuidado> getCuidados() {
        return cuidados;
    }
}

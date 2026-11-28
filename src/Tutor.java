// Classe responsável por representar os tutores dos animais.
// Armazena seus dados pessoais e a lista de animais vinculados a ele.
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Tutor implements Identificavel, Serializable {

    private int id;
    private String nome;
    private String telefone;
    private String email;
    private List<Animal> animais = new ArrayList<>();

    public Tutor(int id, String nome, String telefone, String email) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nNome: " + nome +
                "\nTelefone: " + telefone +
                "\nEmail: " + email;
    }
    public void adicionarAnimal(Animal animal) {
        animais.add(animal);
    }

    public List<Animal> getAnimais() {
        return animais;
    }
}

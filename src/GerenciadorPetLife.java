
import java.util.ArrayList;
import java.util.List;

public class GerenciadorPetLife {

    private List<Animal> animais = new ArrayList<>();
    private List<Tutor> tutores = new ArrayList<>();
    private List<Cuidado> cuidados = new ArrayList<>();

    public void cadastrarAnimal(Animal animal) {
        animais.add(animal);
    }

    public void cadastrarTutor(Tutor tutor) {
        tutores.add(tutor);
    }

    public void cadastrarCuidado(Cuidado cuidado) {
        cuidados.add(cuidado);
    }

    public List<Animal> listarAnimais() {
        return animais;
    }

    public List<Tutor> listarTutores() {
        return tutores;
    }

    public List<Cuidado> listarCuidados() {
        return cuidados;
    }

}

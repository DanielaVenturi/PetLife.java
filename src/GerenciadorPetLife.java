
import java.util.ArrayList;
import java.util.List;

public class GerenciadorPetLife {

    private List<Animal> animais;
    private List<Tutor> tutores;
    private List<Cuidado> cuidados;

    public GerenciadorPetLife() {
        animais = ArquivoDados.carregar("animais.dat");
        tutores = ArquivoDados.carregar("tutores.dat");
        cuidados = ArquivoDados.carregar("cuidados.dat");
    }

    public void cadastrarAnimal(Animal animal) {
        animais.add(animal);
        salvarDados();
    }

    public void cadastrarTutor(Tutor tutor) {
        tutores.add(tutor);
        salvarDados();
    }

    public void cadastrarCuidado(Cuidado cuidado) {
        cuidados.add(cuidado);
        salvarDados();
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

    private void salvarDados() {
        ArquivoDados.salvar("animais.dat", animais);
        ArquivoDados.salvar("tutores.dat", tutores);
        ArquivoDados.salvar("cuidados.dat", cuidados);
    }
}

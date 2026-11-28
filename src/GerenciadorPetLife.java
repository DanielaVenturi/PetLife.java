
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

    public boolean cadastrarCuidado(Cuidado cuidado) {

        Animal animal = buscarAnimalPorId(cuidado.getIdAnimal());

        if (animal == null) {
            return false;
        }

        cuidados.add(cuidado);
        animal.adicionarCuidado(cuidado);

        salvarDados();

        return true;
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

    public Animal buscarAnimalPorId(int id) {

        for (Animal animal : animais) {

            if (animal.getId() == id) {
                return animal;
            }
        }

        return null;
    }

    public boolean vincularAnimalAoTutor(int idTutor, int idAnimal) {

        Tutor tutorEncontrado = null;
        Animal animalEncontrado = null;

        for (Tutor tutor : tutores) {
            if (tutor.getId() == idTutor) {
                tutorEncontrado = tutor;
                break;
            }
        }

        for (Animal animal : animais) {
            if (animal.getId() == idAnimal) {
                animalEncontrado = animal;
                break;
            }
        }

        if (tutorEncontrado == null || animalEncontrado == null) {
            return false;
        }

        tutorEncontrado.adicionarAnimal(animalEncontrado);

        salvarDados();

        return true;
    }

    public List<Animal> listarAnimaisDoTutor(int idTutor) {

        for (Tutor tutor : tutores) {
            if (tutor.getId() == idTutor) {
                return tutor.getAnimais();
            }
        }

        return new ArrayList<>();
    }

    private void salvarDados() {
        ArquivoDados.salvar("animais.dat", animais);
        ArquivoDados.salvar("tutores.dat", tutores);
        ArquivoDados.salvar("cuidados.dat", cuidados);
    }
}
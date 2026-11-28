// Classe principal do Pet Life.
// Apresenta o menu no terminal e permite que o usuário utilize as funcionalidades do sistema.
import java.util.Scanner;
import java.util.List;
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GerenciadorPetLife gerenciador = new GerenciadorPetLife();

        int opcao;

        do {
            System.out.println("\n===== PET LIFE =====");
            System.out.println("1 - Cadastrar tutor");
            System.out.println("2 - Cadastrar cachorro");
            System.out.println("3 - Cadastrar gato");
            System.out.println("4 - Listar tutores");
            System.out.println("5 - Listar animais");
            System.out.println("6 - Cadastrar cuidado");
            System.out.println("7 - Listar cuidados");
            System.out.println("8 - Vincular animal a tutor");
            System.out.println("9 - Listar animais de um tutor");
            System.out.println("10 - Editar Animal ");
            System.out.println("11 -Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("ID do tutor: ");
                    int idTutor = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nomeTutor = scanner.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    Tutor tutor = new Tutor(
                            idTutor, nomeTutor, telefone, email
                    );

                    gerenciador.cadastrarTutor(tutor);

                    System.out.println("Tutor cadastrado!");
                    break;

                case 2:
                    System.out.print("ID do cachorro: ");
                    int idCachorro = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nomeCachorro = scanner.nextLine();

                    System.out.print("Raça: ");
                    String racaCachorro = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idadeCachorro = scanner.nextInt();
                    scanner.nextLine();

                    Cachorro cachorro = new Cachorro(
                            idCachorro, nomeCachorro,
                            racaCachorro, idadeCachorro
                    );

                    gerenciador.cadastrarAnimal(cachorro);

                    System.out.println("Cachorro cadastrado!");
                    break;

                case 3:
                    System.out.print("ID do gato: ");
                    int idGato = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nomeGato = scanner.nextLine();

                    System.out.print("Raça: ");
                    String racaGato = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idadeGato = scanner.nextInt();
                    scanner.nextLine();

                    Gato gato = new Gato(
                            idGato, nomeGato, racaGato, idadeGato
                    );

                    gerenciador.cadastrarAnimal(gato);

                    System.out.println("Gato cadastrado!");
                    break;

                case 4:
                    System.out.println("\n===== TUTORES =====");

                    for (Tutor t : gerenciador.listarTutores()) {
                        System.out.println("\n" + t);
                    }
                    break;

                case 5:
                    System.out.println("\n===== ANIMAIS =====");

                    for (Animal a : gerenciador.listarAnimais()) {
                        System.out.println("\n" + a);
                        System.out.println("Som: " + a.emitirSom());
                    }
                    break;

                case 6:
                    System.out.print("ID do animal: ");
                    int idAnimal = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Tipo de cuidado (Vacina, Consulta, Medicamento): ");
                    String tipo = scanner.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = scanner.nextLine();

                    System.out.print("Data (DD/MM/AAAA): ");
                    String data = scanner.nextLine();

                    System.out.print("ID do cuidado: ");
                    int idCuidado = scanner.nextInt();
                    scanner.nextLine();

                    Cuidado cuidado = new Cuidado(
                            idCuidado, idAnimal, tipo, descricao, data
                    );

                    if (gerenciador.cadastrarCuidado(cuidado)) {
                        System.out.println("Cuidado cadastrado com sucesso!");
                    } else {
                        System.out.println("Animal não encontrado!");
                    }

                    break;
                case 7:
                    System.out.println("\n===== CUIDADOS CADASTRADOS =====");

                    if (gerenciador.listarCuidados().isEmpty()) {
                        System.out.println("Nenhum cuidado cadastrado.");
                    } else {
                        for (Cuidado c : gerenciador.listarCuidados()) {
                            System.out.println("\n" + c);
                        }
                    }

                    break;
                case 8:
                    System.out.print("ID do tutor: ");
                    int idTutorVinculo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("ID do animal: ");
                    int idAnimalVinculo = scanner.nextInt();
                    scanner.nextLine();

                    if (gerenciador.vincularAnimalAoTutor(idTutorVinculo, idAnimalVinculo)) {
                        System.out.println("Animal vinculado ao tutor com sucesso!");
                    } else {
                        System.out.println("Tutor ou animal não encontrado!");
                    }
                    break;
                case 9:
                    System.out.print("Digite o ID do tutor: ");
                    int idTutorConsulta = scanner.nextInt();
                    scanner.nextLine();

                    List<Animal> animaisDoTutor = gerenciador.listarAnimaisDoTutor(idTutorConsulta);

                    if (animaisDoTutor.isEmpty()) {
                        System.out.println("Nenhum animal encontrado para esse tutor.");
                    } else {
                        System.out.println("\n--- ANIMAIS DO TUTOR ---");

                        for (Animal animal : animaisDoTutor) {
                            System.out.println(animal);
                        }
                    }
                    break;
                case 10:
                    System.out.print("Digite o ID do animal que deseja editar: ");
                    int idAnimalEditar = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Novo nome: ");
                    String novoNome = scanner.nextLine();

                    System.out.print("Nova raça: ");
                    String novaRaca = scanner.nextLine();

                    System.out.print("Nova idade: ");
                    int novaIdade = scanner.nextInt();
                    scanner.nextLine();

                    if (gerenciador.atualizarAnimal(idAnimalEditar, novoNome, novaRaca, novaIdade)) {
                        System.out.println("Animal atualizado com sucesso!");
                    } else {
                        System.out.println("Animal não encontrado!");
                    }
                    break;
                case 11:
                    System.out.println("Encerrando o Pet Life...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 1111);

        scanner.close();
    }
}

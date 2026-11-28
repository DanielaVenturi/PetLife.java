
import java.util.Scanner;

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
            System.out.println("6 - Sair");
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
                    System.out.println("Encerrando o Pet Life...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 6);

        scanner.close();
    }
}

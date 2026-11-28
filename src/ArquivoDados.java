// Classe responsável por salvar e carregar os dados do sistema em arquivos.
// Utiliza serialização para manter as informações mesmo após fechar o programa.
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoDados {

    public static void salvar(String nomeArquivo, List<?> dados) {

        try (ObjectOutputStream saida = new ObjectOutputStream(
                new FileOutputStream(nomeArquivo))) {

            saida.writeObject(new ArrayList<>(dados));

            System.out.println("Dados salvos com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar os dados: " + e.getMessage());
        }
    }

    public static <T> List<T> carregar(String nomeArquivo) {

        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(nomeArquivo))) {

            return (List<T>) entrada.readObject();

        } catch (FileNotFoundException e) {
            return new ArrayList<>();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar os dados: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}

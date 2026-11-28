
public class Main {

    public static void main(String[] args) {

        Tutor tutor = new Tutor(
                1,
                "Ana",
                "47999999999",
                "ana@email.com"
        );

        Cachorro cachorro = new Cachorro(
                1, "Rex", "Labrador", 3
        );

        Gato gato = new Gato(
                2, "Mia", "Siamês", 2
        );

        tutor.adicionarAnimal(cachorro);
        tutor.adicionarAnimal(gato);

        Cuidado vacina = new Cuidado(
                1, 1, "Vacina", "Vacina antirrábica", "28/11/2026"
        );

        Cuidado consulta = new Cuidado(
                2, 2, "Consulta", "Consulta veterinária", "28/11/2026"
        );

        cachorro.adicionarCuidado(vacina);
        gato.adicionarCuidado(consulta);



        //Resultados
        System.out.println("===== PET LIFE =====");

        System.out.println("\nTUTOR:");
        System.out.println(tutor);

        System.out.println("\nANIMAIS DO TUTOR:");

        for (Animal animal : tutor.getAnimais()) {
            System.out.println("\n" + animal);
            System.out.println("Som: " + animal.emitirSom());

            System.out.println("\nCUIDADOS:");

            for (Cuidado cuidado : animal.getCuidados()) {
                System.out.println(cuidado);
            }
        }
    }
}

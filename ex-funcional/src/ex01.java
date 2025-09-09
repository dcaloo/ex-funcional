
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ex01 {
    public static void main(String[] args) {
        String[] nomes = {"Fernandinho", "Dudu", "Gilmarzin", "Vitinho", "Selminizinho", "Adrianinho"};
        List<String> lista = Arrays.asList(nomes);

        //Seleciona todos os nomes que começam com a letra "A"
        lista.stream().filter(nome -> nome.startsWith("A")).map(nome -> nome.toLowerCase()).forEach(System.out::println);



    }
}

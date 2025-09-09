import java.util.stream.IntStream;

public class Exemplo01 {
    public static void main(String[] args) {
        int[] x = {7, 4, 6, 1, 2, 3, 5, 8, 9};
        IntStream fluxo = IntStream.of(x);

        fluxo.filter(valor -> valor % 2 == 1).sorted().forEach(valor -> System.out.println(valor));
    }
}


import java.util.stream.IntStream;

public class Exemplo01 {
    public static void main(String[] args) {
        int[] x = {7, 4, 6, 1, 2, 3, 5, 8, 9};
        IntStream fluxoImp = IntStream.of(x);
        IntStream fluxoPar = IntStream.of(x);
        IntStream fluxoSoma = IntStream.of(x);

        System.out.println("Vetor ");

        //filtra apenas os números impares e coloca em ordem crescente
        System.out.println("filtra apenas os números impares e coloca em ordem crescente: ");
        fluxoImp.filter(valor -> valor % 2 == 1).sorted().forEach(valor -> System.out.println(valor));

        System.out.println("-----------------------------------------------------------------------------------");
        //Filtra os numeros pares, somar 10 unidades e colocar em ordem crescente
        System.out.println("Filtra os numeros pares, somar 10 unidades e colocar em ordem crescente: ");
        fluxoPar.filter(valor -> valor % 2 == 0).map(valor -> valor += 10).sorted().forEach(valor -> System.out.println(valor));

        System.out.println("-----------------------------------------------------------------------------------");
        //Impressao da soma dos elementos
        int total = fluxoSoma.reduce(0, (a, b) -> a + b);
        System.out.println("Impressão da soma dos elementos: ");
        System.out.println(total);
    }
}

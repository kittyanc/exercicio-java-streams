import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        ///// criando a lista com 8 produtos (tudo minusculo e sem acentos)
        List<Produto> produtos = new ArrayList<>();
        produtos.add(new Produto("notebook", 3500.0, "eletronicos"));
        produtos.add(new Produto("smartphone", 1200.0, "eletronicos"));
        produtos.add(new Produto("monitor", 800.0, "eletronicos"));
        produtos.add(new Produto("mouse", 50.0, "eletronicos"));
        produtos.add(new Produto("java iniciante", 150.0, "livros"));
        produtos.add(new Produto("clean code", 250.0, "livros"));
        produtos.add(new Produto("senhor dos aneis", 120.0, "livros"));
        produtos.add(new Produto("design patterns", 180.0, "livros"));

        // A- foreach e if tradicional
        System.out.println(" eletronicos (foreach e if)");
        produtos.forEach(p -> {
            if (p.getCategoria().equals("eletronicos")) {
                System.out.println(p.getNome());
            }
        });

        // A -- stream e filter
        System.out.println("\n-- eletronicos (stream) ---");
        produtos.stream()
                .filter(p -> p.getCategoria().equals("eletronicos"))
                .forEach(p -> System.out.println(p.getNome()));

        // B -- nova lista com precos maiores que 500
        System.out.println("\n precos maiores que 500git i");
        List<Double> precosMaioresQue500 = produtos.stream()
                .filter(p -> p.getPreco() > 500.0)
                .map(Produto::getPreco)
                .collect(Collectors.toList());
        System.out.println(precosMaioresQue500);

        // C -- valor total do estoque da categoria livros
        System.out.println("\n--- total estoque de livros ---");
        double totalLivros = produtos.stream()
                .filter(p -> p.getCategoria().equals("livros"))
                .mapToDouble(Produto::getPreco)
                .sum();
        System.out.println("total: " + totalLivros);

        // F - criando stream para obter lista de nomes
        // (coloquei a letra f antes da letra e, para que a excecao da letra e nao pare o programa antes de imprimir isso)
        System.out.println("\n--- lista de nomes dos produtos ---");
        
        // usando expressao lambda
        List<String> nomesLambda = produtos.stream()
                .map(p -> p.getNome())
                .collect(Collectors.toList());
        System.out.println(nomesLambda); // adicione esta linha para resolver o aviso

        // usando referencia de metodo
        List<String> nomesReferencia = produtos.stream()
                .map(Produto::getNome)
                .collect(Collectors.toList());
        System.out.println(nomesReferencia);

        // E - chamando o metodo buscarprodutopornome
        System.out.println("\n--- buscando produtos ---");
        
        // primeiro com um nome de produto que existe
        Optional<Produto> produtoExistente = buscarProdutoPorNome(produtos, "notebook");
        produtoExistente.ifPresent(p -> System.out.println("encontrado: " + p.getNome()));

        // depois com um nome que nao existe (isso vai lancar a runtimeexception)
        Optional<Produto> produtoInexistente = buscarProdutoPorNome(produtos, "teclado");
        produtoInexistente.orElseThrow(() -> new RuntimeException("produto nao encontrado!"));
    }

    // D metodo para buscar produto por nome retornando optional
    public static Optional<Produto> buscarProdutoPorNome(List<Produto> produtos, String nome) {
        return produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
}
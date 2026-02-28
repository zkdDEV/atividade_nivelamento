import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Desafio3 {

    private static List<Produto> produtos = new ArrayList<>();
    private static Double saldoFinanceiro = 100.00;

    public static void main(String[] args){
        // Variáveis de objetos de classes de estilização e captura
        NumberFormat moedaBrasil = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        Scanner scanner = new Scanner(System.in);

        System.out.println("#############################################################################");
        while(true){
            System.out.println("Escolha a operação a ser feita (use os números)");
            System.out.println("1 - Compra");
            System.out.println("2 - Venda");
            System.out.println("3 - Estoque");
            System.out.println("4 - Financeiro");
            System.out.println("5 - Fechar Programa");
            System.out.println("#############################################################################");
            int operacaoEscolhida = scanner.nextInt();

            switch (operacaoEscolhida){
                case 1:
                    System.out.println("#############################################################################");
                    System.out.println("Digite o código do produto: ");
                    String codigoProduto = scanner.next();
                    System.out.println("Digite o nome do produto comprado: ");
                    String nomeProduto = scanner.next();
                    System.out.println("Digite o preço do produto (Ex: 32,80): ");
                    Double valorProduto = scanner.nextDouble();
                    System.out.println("Digite a quantidade de produtos comprados: ");
                    Integer quantidadeProduto = scanner.nextInt();
                    System.out.println("#############################################################################");

                    boolean resultado = validarProduto(codigoProduto, nomeProduto, valorProduto, quantidadeProduto, produtos);
                    if(resultado) {
                        adicionarProduto(codigoProduto, nomeProduto, valorProduto, quantidadeProduto, produtos);
                        System.out.println("O produto foi adicionado com Sucesso!");
                        System.out.println("INFORMAÇÕES IMPORTANTES:");
                        System.out.println("SALDO ANTIGO: " + moedaBrasil.format(saldoFinanceiro));
                        System.out.println("VALOR DA COMPRA: " + moedaBrasil.format(valorProduto * quantidadeProduto));
                        saldoFinanceiro = saldoFinanceiro - (valorProduto * quantidadeProduto);
                        System.out.println("SALDO ATUAL: " + moedaBrasil.format(saldoFinanceiro));
                        System.out.println("#############################################################################");
                    }
                    break;
                case 2:
                    System.out.println("#############################################################################");
                    System.out.println("Digite o CÓDIGO do produto:");
                    System.out.println("#############################################################################");
                    String codigo = scanner.next();
                    Produto produto = buscarProduto(codigo, produtos);
                    if(produto == null){
                        System.out.println("#############################################################################");
                        System.out.println("O CÓDIGO É INVÁLIDO!");
                        System.out.println("#############################################################################");
                    } else {
                        System.out.println("#############################################################################");
                        exibirProduto(produto);
                        System.out.println("Quantas unidades você deseja vender? (Máximo: " + produto.getQuantidade() + ")");
                        System.out.println("OBS: Se deseja cancelar a venda, digite '0'");
                        System.out.println("#############################################################################");
                        Integer quantidade = scanner.nextInt();
                        if(quantidade == 0) {
                            continue;
                        } else if(quantidade > produto.getQuantidade() || quantidade < 0) {
                            System.out.println("#############################################################################");
                            System.out.println("VALOR DIGITADO É INVÁLIDO!");
                            System.out.println("#############################################################################");
                        } else {

                            if (quantidade.equals(produto.getQuantidade())) {
                                removerProduto(produto, produtos);
                            } else {
                                produto.setQuantidade(produto.getQuantidade() - quantidade);
                            }

                            Double precoLucro = produto.getPreco() * 0.05;
                            Double precoDeVendaPorUnidade = produto.getPreco() + precoLucro;
                            Double precoDeVendaTotal = precoDeVendaPorUnidade * quantidade;
                            System.out.println("#############################################################################");
                            System.out.println("INFORMAÇÕES DE VENDA: ");
                            System.out.println("SALDO ANTIGO: " + moedaBrasil.format(saldoFinanceiro));
                            System.out.println("PREÇO UNIDADE (SEM LUCRO): " + produto.getPrecoFormatado());
                            System.out.println("LUCRO: " + moedaBrasil.format(precoLucro));
                            System.out.println("PREÇO UNIDADE (COM LUCRO): " + moedaBrasil.format(precoDeVendaPorUnidade));
                            System.out.println("PREÇO TOTAL: " + moedaBrasil.format(precoDeVendaTotal));
                            saldoFinanceiro += precoDeVendaTotal;
                            System.out.println("SALDO ATUAL: " + moedaBrasil.format(saldoFinanceiro));
                            System.out.println("#############################################################################");
                        }
                    }
                    break;
                case 3:
                    visualizarEstoque(produtos);
                    break;
                case 4:
                    visualizarSaldo();
                    break;
                case 5:
                    fecharPrograma();
                    break;
                default:
                    System.out.println("#############################################################################");
                    System.out.println("A OPERAÇÃO DIGITADA É INVÁLIDA!");
                    System.out.println("#############################################################################");
            }

        }

    }

    private static boolean validarProduto(String codigoProduto, String nomeProduto, Double valorProduto, Integer quantidadeProduto, List<Produto> produtos) {
        NumberFormat moedaBrasil = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        Produto produtoDaLista = buscarProduto(codigoProduto, produtos);

        if(codigoProduto.isEmpty() || nomeProduto.isEmpty()){
            System.out.println("#############################################################################");
            System.out.println("É PRECISO PREENCHER O CÓDIGO E NOME DO PRODUTO CORRETAMENTE!");
            System.out.println("#############################################################################");
            return false;
        } else if (valorProduto <= 0 || quantidadeProduto <= 0) {
            System.out.println("#############################################################################");
            System.out.println("O PREÇO E A QUANTIDADE DE PRODUTOS DEVEM SER PREENCHIDOS COM VALORES \nACIMA DE ZERO!");
            System.out.println("#############################################################################");
            return false;
        } else if(valorProduto * quantidadeProduto > saldoFinanceiro){
            System.out.println("#############################################################################");
            System.out.println("Não é possível registrar uma compra que gaste mais do que está no \nsaldo financeiro!");
            System.out.println("SALDO ATUAL: " + moedaBrasil.format(saldoFinanceiro));
            System.out.println("VALOR DA COMPRA: " + moedaBrasil.format(valorProduto * quantidadeProduto));
            System.out.println("#############################################################################");
            return false;
        } else if(produtoDaLista != null) {
            System.out.println("#############################################################################");
            System.out.println("JÁ EXISTE UM PRODUTO COM ESSE CÓDIGO!");
            System.out.println("#############################################################################");
            return false;
        }  else {
            return true;
        }
    }

    public static Produto buscarProduto(String codigoProduto, List<Produto> produtos) {
        Produto produtoEncontrado = null;
        for (Produto produto : produtos) {
            if (produto.getCodigo().equals(codigoProduto.toUpperCase())) {
                produtoEncontrado = produto;
            }
        }
        return produtoEncontrado;
    }

    private static void adicionarProduto(String codigoProduto, String nomeProduto, Double valorProduto, Integer quantidadeProduto, List<Produto> produtos) {
        Produto novoProduto = new Produto();
        novoProduto.setCodigo(codigoProduto.toUpperCase());
        novoProduto.setNome(nomeProduto.toUpperCase());
        novoProduto.setPreco(valorProduto);
        novoProduto.setQuantidade(quantidadeProduto);
        produtos.add(novoProduto);
    }

    public static void exibirProduto(Produto produto) {
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("INFORMAÇÕES DO PRODUTO: ");
        System.out.println("Código: " + produto.getCodigo() + " | Nome: " + produto.getNome() + "| Quantidade: " + produto.getQuantidade() + " | Preço Unidade: " + produto.getPrecoFormatado() + " | Preço Total: " + produto.getPrecoTotalFormatado() );
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------");
    }

    private static void removerProduto(Produto produto, List<Produto> produtos) {
        produtos.remove(produto);
    }

    public static void visualizarEstoque(List<Produto> produtos) {
        if(produtos == null || produtos.isEmpty()){
            System.out.println("#############################################################################");
            System.out.println("O ESTOQUE ESTÁ VAZIO!");
            System.out.println("#############################################################################");
        } else {
            System.out.println("#############################################################################################################################################");
            produtos.forEach(produto -> {
                System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("Código: " + produto.getCodigo() + " | Nome: " + produto.getNome() + " | Quantidade: " + produto.getQuantidade() + " | Preço Unidade: " + produto.getPrecoFormatado() + " | Preço Total: " + produto.getPrecoTotalFormatado() );
            });
            System.out.println("#############################################################################################################################################");
        }
    }

    private static void visualizarSaldo() {
        NumberFormat moedaBrasil = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        System.out.println("#############################################################################");
        System.out.println("SALDO ATUAL: " + moedaBrasil.format(saldoFinanceiro));
        System.out.println("#############################################################################");
    }

    private static void fecharPrograma(){
        System.out.println("#############################################################################");
        System.out.println("FECHANDO PROGRAMA...");
        System.out.println("#############################################################################");
        System.exit(0);
    }
}

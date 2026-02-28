import java.text.NumberFormat;
import java.util.Locale;

public class Produto {

    private String codigo;

    private String nome;

    private Double preco;

    private Integer quantidade;

    public Produto() {}

    public Produto(String codigo, String nome, Double preco, Integer quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getPrecoTotalFormatado() {
        NumberFormat moedaBrasil = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return moedaBrasil.format(preco * quantidade);
    }

    public String getPrecoFormatado() {
        NumberFormat moedaBrasil = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return moedaBrasil.format(preco);
    }
}

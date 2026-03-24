package so.ifsc.Lista.Ex4;

public class Produto {
    private String titulo;
    private double valor;
    private String categoria;

    public Produto(String titulo, double valor, String categoria) {
        this.titulo = titulo;
        this.valor = valor;
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "titulo='" + titulo + '\'' +
                ", valor=" + valor +
                ", categoria='" + categoria + '\'' +
                '}';
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}

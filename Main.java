package so.ifsc.Lista.Ex4;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Teclado", 200,"Periférico");
        Produto p2 = new Produto("Mouse", 120,"Periférico");
        Produto p3 = new Produto("Processador I3", 599,"Hardware");
        Produto p4 = new Produto("Placa de vídeo", 2300,"Hardware");
        Produto p5 = new Produto("Cadeira", 990,"Escritório");
        Produto p6 = new Produto("Notebook Gamer", 5020,"Eletrônicos");
        Produto p7 = new Produto("PS5", 3330,"Eletrônicos");

        List<Produto> produtos = Arrays.asList(p1,p2,p3,p4,p5,p6,p7);

        for(Produto product : produtos){
            System.out.println(product.toString());
        }

        List<Produto> valorCat = produtos.stream()
                .filter(produto -> produto.getValor() > 100 )
                .filter(produto -> produto.getCategoria().equals("Eletrônicos"))
                .collect(Collectors.toList());
        List<Produto> sorted = produtos.stream()
                        .sorted(Comparator.comparingDouble(produto -> produto.getValor()))
                        .collect(Collectors.toList());
        System.out.println("==Filtrados==");
        System.out.println(valorCat);
        System.out.println("==Filtro 2==");
        System.out.println(sorted);
    }
}

package br.com.cotiinformatica.entities;

import java.util.List;

@lombok.Getter
@lombok.Setter
public class Produto {

    private Integer id;
    private String nome;
    private Double preco;
    private List<Pedido> pedidos;
}

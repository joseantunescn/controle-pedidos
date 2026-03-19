package br.com.cotiinformatica.entities;

import java.util.List;

@lombok.Getter
@lombok.Setter
public class Cliente {

    private Integer id;
    private String nome;
    private String email;
    private List<Pedido> pedidos;
}

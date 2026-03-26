package com.github.keyladayanaji.ms.pedidos.dto;

import com.github.keyladayanaji.ms.pedidos.entities.ItemDoPedido;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class ItemDoPedidoDTO {

    private Long id;

    @NotNull(message = "Quantidade requerido")
    @Positive(message = "Quantidade deve ser um numero positivo")
    private  Integer quantidade;
    @NotNull(message =  "Descricao requeridade")
    private  String descricao;
    @NotNull(message = "Preço unitario e requerido")
    @Positive(message = "O preço unitario deve ser um valor positivo e maior que zero")
    private BigDecimal precoUnitario;

    public ItemDoPedidoDTO(ItemDoPedido itemDoPedido){

        id = itemDoPedido.getId();
        quantidade = itemDoPedido.getQuantidade();
        descricao = itemDoPedido.getDescricao();
        precoUnitario = itemDoPedido.getPrecoUnitario();
    }
}

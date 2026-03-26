package com.github.keyladayanaji.ms.pedidos.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.extern.apachecommons.CommonsLog;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "tb_item_do_pedido")
public class ItemDoPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Integer quantidade;
    @Column(nullable = false)
    private String descricao;
    @Column(nullable = false)
    private BigDecimal precoUnitario;

    //relacionamneto
    @ManyToOne(optional = false)
    @JoinColumn(name = "pedido_id")
    private  Pedido pedido;


}

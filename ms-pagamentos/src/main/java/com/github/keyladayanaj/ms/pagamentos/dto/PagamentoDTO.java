package com.github.keyladayanaj.ms.pagamentos.dto;

import com.github.keyladayanaj.ms.pagamentos.entities.Pagamento;
import com.github.keyladayanaj.ms.pagamentos.entities.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class PagamentoDTO {

    private  Long id;

    public PagamentoDTO(Pagamento pagamento) {
        this.id = pagamento.getId();;
        this.valor = pagamento.getValor();
        this.nome = pagamento.getNome();
        this.numeroCartao = pagamento.getNumeroCartao();
        this.validade = pagamento.getValidade();
        this.codigoSeguranca = pagamento.getCodigoSeguranca();
        this.status = pagamento.getStatus();
        this.pedidoId = pagamento.getPedidoId();
    }

    @NotNull(message = "O capo valor é obrigatório")
    @Positive(message = "O valor do pagamento deve ser um número positivo")
    private BigDecimal valor;
    @NotBlank(message = "O campo nome é obrogatório")
    @Size(min = 3, max = 50, message = "O nome deve conter entre 3 e 50 caracteres")
    private String nome;
    @NotBlank(message = "O campo número do cartão é obrigatório")
    @Size(min = 16, max = 16, message = "Número do cartão deve ter 16 caracteres")
    private String numeroCartao;
    @NotBlank(message = "O campo validade é obrogatório")
    private String validade;
    @NotBlank(message = "O codigo de segurança é obrigatório")
    @Size(min = 3, max = 3 , message = "Código de segurança deve ter 3 caracteres")
    private String codigoSeguranca;
    private Status status;
    @NotNull(message = "O campo ID do pedido é obrogatório")
    private Long pedidoId;
}

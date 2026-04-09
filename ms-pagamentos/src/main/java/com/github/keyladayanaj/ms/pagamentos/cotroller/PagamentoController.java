package com.github.keyladayanaj.ms.pagamentos.cotroller;

import com.github.keyladayanaj.ms.pagamentos.dto.PagamentoDTO;
import com.github.keyladayanaj.ms.pagamentos.service.PagamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    @Autowired
    private PagamentoService pagamentoService;

    @GetMapping
    public ResponseEntity<List<PagamentoDTO>> getAll(){
        List<PagamentoDTO> pagamentoDTOS = pagamentoService.finAllPagamentos();
        return ResponseEntity.ok(pagamentoDTOS);
    }

    @GetMapping("/{id}")
    public  ResponseEntity<PagamentoDTO> getById(@PathVariable Long id){

        PagamentoDTO pagamentoDTO = pagamentoService.findPagamentoById(id);
        return  ResponseEntity.ok(pagamentoDTO);
    }

    @PostMapping
    private ResponseEntity<PagamentoDTO> createPagamento(@RequestBody
                                                         @Valid PagamentoDTO pagamentoDTO){

        pagamentoDTO = pagamentoService.savePagamento(pagamentoDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
    }

}

package com.bn.springsecurity.services;

import com.bn.springsecurity.models.ProdutoModels;
import com.bn.springsecurity.repository.ProdutoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/Produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepositorio repositorio;

    @PostMapping
    public ResponseEntity<ProdutoModels> criar(@RequestBody ProdutoModels produtoModels){
        ProdutoModels criacao = repositorio.save(produtoModels);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criacao.getId())
                .toUri();
        return ResponseEntity.created(uri).body(criacao);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoModels>> findAll() {
        List<ProdutoModels> listar = repositorio.findAll();
        return ResponseEntity.ok().body(listar);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProdutoModels> deletar(@PathVariable Long id){
        repositorio.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

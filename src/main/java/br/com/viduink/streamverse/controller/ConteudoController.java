package br.com.viduink.streamverse.controller;

import java.util.List;

import org.springframework.boot.micrometer.observation.autoconfigure.ObservationProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.viduink.streamverse.model.Conteudo;
import br.com.viduink.streamverse.service.ConteudoService;

@RequestMapping("/conteudos")
@RestController
public class ConteudoController {

    private final ConteudoService conteudoService;

    public ConteudoController(ConteudoService conteudoService) {
        this.conteudoService = conteudoService;
    }

    @GetMapping
    public List<Conteudo> listar() {
        return conteudoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Conteudo> buscarPorId(@PathVariable Long id) {
        Conteudo conteudo = conteudoService.buscarPorId(id);
        if (conteudo == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(conteudo);
    }

    @PostMapping
    public ResponseEntity<Conteudo> cadastrar(@RequestBody Conteudo conteudo) {
        Conteudo salvo = conteudoService.cadastrar(conteudo);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Conteudo> atualizar(@PathVariable Long id, @RequestBody Conteudo conteudo) {
        Conteudo atualizado = conteudoService.atualizar(id, conteudo);
        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        boolean excluiu = conteudoService.excluir(id);
        if (!excluiu) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

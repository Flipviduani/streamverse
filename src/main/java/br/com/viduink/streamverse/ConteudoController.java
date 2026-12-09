package br.com.viduink.streamverse;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/conteudos")
@RestController
public class ConteudoController {

    @GetMapping
    public String listar(){
        return "Listando os conteúdos aqui...";
    }

    @GetMapping("/{id}")
    public String buscarPorId(@PathVariable Long id){
        return "Buscando um conteúdo do id = " + id;
    }

    @PostMapping
    public Conteudo cadastrar(@RequestBody Conteudo conteudo){
        return conteudo;
    }

    @PutMapping("/{id}")
    public String atualizar(@PathVariable Long id, @RequestBody Conteudo conteudo){
        String titulo = conteudo.getTitulo();
        return "Alterando um conteúdo novo para o título novo..." + titulo;
    }

    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Long id){
        return "Excluindo conteúdo id = " + id;
    }
}

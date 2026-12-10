package br.com.viduink.streamverse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.viduink.streamverse.model.Conteudo;
import br.com.viduink.streamverse.repository.ConteudoRepository;

@Service
public class ConteudoService {

    private final ConteudoRepository conteudoRepository;

    public ConteudoService(ConteudoRepository conteudoRepository){
        this.conteudoRepository = conteudoRepository;
    }

    public Conteudo buscarPorId(Long id){
        return conteudoRepository.findById(id).orElse(null);
    }

    public List<Conteudo> listar() {
        return conteudoRepository.findAll();
    }

    public Conteudo cadastrar(Conteudo conteudo) {
        return conteudoRepository.save(conteudo);
    }

    public Conteudo atualizar(Long id, Conteudo dados){
        Conteudo conteudo = conteudoRepository.findById(id).orElse(null);

        if (conteudo ==null) {
            return null;
        }

        conteudo.setTitulo(dados.getTitulo());
        conteudo.setDescricao(dados.getDescricao());
        conteudo.setTipo(dados.getTipo());
        conteudo.setGenero(dados.getGenero());
        conteudo.setUrlCapa(dados.getUrlCapa());
        conteudo.setUrlBanner(dados.getUrlBanner());

        return conteudoRepository.save(conteudo);
    }

    public boolean excluir(Long id) {
        if (!conteudoRepository.existsById(id)) {
            return false;
        }
        conteudoRepository.deleteById(id);
        return true;
    }

}

package br.com.viduink.streamverse.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.viduink.streamverse.model.Conteudo;

public interface ConteudoRepository extends JpaRepository<Conteudo, Long> {
}

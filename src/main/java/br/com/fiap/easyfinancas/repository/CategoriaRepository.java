package br.com.fiap.easyfinancas.repository;

import br.com.fiap.easyfinancas.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
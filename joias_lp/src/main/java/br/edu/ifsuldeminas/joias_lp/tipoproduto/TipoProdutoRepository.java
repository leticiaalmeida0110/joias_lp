
package br.edu.ifsuldeminas.joias_lp.tipoproduto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoProdutoRepository
        extends JpaRepository<TipoProduto, Integer> {

    Page<TipoProduto> findAllByAtivoTrue(Pageable paginacao);

}

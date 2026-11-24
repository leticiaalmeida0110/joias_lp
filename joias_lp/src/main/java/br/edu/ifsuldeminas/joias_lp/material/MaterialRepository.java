
package br.edu.ifsuldeminas.joias_lp.material;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaterialRepository
        extends JpaRepository<Material, Integer> {

    Page<Material> findAllByAtivoTrue(Pageable paginacao);

}

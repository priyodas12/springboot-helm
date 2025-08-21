package lab.springboot.springboothelm.orm.dao;

import lab.springboot.springboothelm.orm.model.CommerceProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommerceProductDao extends JpaRepository<CommerceProduct, Long> {
}

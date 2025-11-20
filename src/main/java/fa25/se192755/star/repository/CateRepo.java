package fa25.se192755.star.repository;

import fa25.se192755.star.entity.Cate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CateRepo extends JpaRepository<Cate, Long> {
}

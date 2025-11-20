package fa25.se192755.star.repository;

import fa25.se192755.star.entity.Image;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImageRepo extends CrudRepository<Image, Long> {

    List<Image> findByCate_IdOrderByIdAsc(Long cateId);
}

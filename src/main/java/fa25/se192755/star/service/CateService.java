package fa25.se192755.star.service;

import fa25.se192755.star.entity.Cate;

import java.util.List;

public interface CateService {
    List<Cate> findAll();
    Cate findById(Long id);
}

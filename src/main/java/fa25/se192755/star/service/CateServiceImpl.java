package fa25.se192755.star.service;

import fa25.se192755.star.entity.Cate;
import fa25.se192755.star.repository.CateRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CateServiceImpl implements CateService {

    private final CateRepo cateRepository;

    @Override
    public List<Cate> findAll() {
        return cateRepository.findAll();
    }

    @Override
    public Cate findById(Long id) {
        return cateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Cate id = " + id));
    }
}

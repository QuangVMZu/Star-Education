package fa25.se192755.star.service;

import fa25.se192755.star.entity.Image;
import fa25.se192755.star.repository.ImageRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {

    private final ImageRepo imageRepository;

    @Override
    public List<Image> getImagesByCateOrdered(Long cateId) {
        return imageRepository.findByCate_IdOrderByIdAsc(cateId);
    }

    @Override
    public List<Image> getImagesByCate(Long cateId) {
        return imageRepository.findByCate_IdOrderByIdAsc(cateId);
    }
}

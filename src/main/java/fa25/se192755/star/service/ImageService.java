package fa25.se192755.star.service;

import fa25.se192755.star.entity.Image;

import java.util.List;

public interface ImageService {
    List<Image> getImagesByCateOrdered(Long cateId);

    // có thể giữ hoặc bỏ, nhưng để thống nhất ta dùng chung
    List<Image> getImagesByCate(Long cateId);
}

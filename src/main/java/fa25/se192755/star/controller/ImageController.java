package fa25.se192755.star.controller;

import fa25.se192755.star.entity.Cate;
import fa25.se192755.star.entity.Image;
import fa25.se192755.star.service.CateService;
import fa25.se192755.star.service.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ImageController {

    private final CateService cateService;
    private final ImageService imageService;

    @GetMapping("/")
    public String homeRedirect() {
        return "redirect:/images/minigame";
    }

    // ⭐ Trang chọn Minigame
    @GetMapping("/images/minigame")
    public String showMinigameSelect() {
        return "minigame-select"; // minigame-select.html
    }

    // ⭐ Trang chọn Nhóm (Group1, Group2)
    @GetMapping("/images/groups")
    public String showGroupSelection(Model model) {

        List<Cate> groups = cateService.findAll().stream()
                .filter(c -> c.getName().equalsIgnoreCase("Group1")
                        || c.getName().equalsIgnoreCase("Group2"))
                .toList();

        model.addAttribute("groups", groups);

        return "group-select";
    }

    // ⭐ Trang fullscreen (hiển thị ảnh + countdown + next)
    @GetMapping("/images/fullscreen")
    public String showFullScreen(
            @RequestParam("cateId") Long cateId,
            Model model
    ) {
        List<Image> images = imageService.getImagesByCateOrdered(cateId);

        List<String> imageUrls = images.stream()
                .map(Image::getUrl)
                .toList();

        model.addAttribute("imageUrls", imageUrls);
        model.addAttribute("cateId", cateId);
        model.addAttribute("countdownSeconds", 300); // 5 phút

        return "image-fullscreen";
    }
}

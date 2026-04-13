package com.rikkei.session07_01.Bai1;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bai1/profile")
public class RestaurantProfileController {

    @GetMapping("/html")
    public String showHtmlForm() {
        return "Bai1/profile-form-html";
    }

    @PostMapping("/update-html")
    public String updateByHtml(@ModelAttribute RestaurantProfile profile, Model model) {
        // Mô phỏng bước lưu DB: ở bài này mình chỉ đẩy dữ liệu ra màn hình để kiểm tra bind.
        model.addAttribute("profile", profile);
        model.addAttribute("source", "HTML thuần");
        return "Bai1/result";
    }

    @GetMapping("/thymeleaf")
    public String showThymeleafForm(Model model) {
        model.addAttribute("restaurantProfile", new RestaurantProfile());
        return "Bai1/profile-form-thymeleaf";
    }

    @PostMapping("/update-thymeleaf")
    public String updateByThymeleaf(@ModelAttribute("restaurantProfile") RestaurantProfile profile, Model model) {
        model.addAttribute("profile", profile);
        model.addAttribute("source", "Thymeleaf");
        return "Bai1/result";
    }
}


package org.example.bai4;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("shopData")
public class ShopRegistrationController {

    // Khởi tạo đối tượng ban đầu nếu chưa có trong Session
    @ModelAttribute("shopData")
    public ShopRegistration setUpForm() {
        return new ShopRegistration();
    }

    // Bước 1: Hiển thị form cá nhân
    @GetMapping("/register/step1")
    public String showStep1(@ModelAttribute("shopData") ShopRegistration data) {
        return "registration/step1";
    }

    // Bước 2: Nhận data bước 1, hiển thị form gian hàng
    @PostMapping("/register/step2")
    public String showStep2(@ModelAttribute("shopData") ShopRegistration data) {
        // Lúc này shopData đã có thông tin cá nhân từ bước 1
        return "registration/step2";
    }

    // Bước 3: Xác nhận và LƯU DB
    @PostMapping("/register/finish")
    public String finishRegistration(
            @ModelAttribute("shopData") ShopRegistration data,
            SessionStatus status, // Công cụ dọn dẹp Session
            Model model) {

        // 1. Lưu vào Database (Ví dụ: shopRepository.save(data))
        System.out.println("Đã lưu Shop: " + data.getShopName());

        // 2. GIẢI QUYẾT BẪY TRÀN RAM: Dọn dẹp bộ nhớ
        // Lệnh này báo cho Spring xóa đối tượng "shopData" khỏi Session ngay lập tức
        status.setComplete();

        model.addAttribute("message", "Chúc mừng! Gian hàng đã được tạo thành công.");
        return "registration/success";
    }
}
package Bai3.controller;
import Bai2.common.Dish;
import Bai3.service.AdminDishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminDishController {

    private final AdminDishService service = new AdminDishService();

    @GetMapping("/bai3/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {

        Dish dish = service.findById(id);
        if (dish == null) {
            model.addAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai2/dishes";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}
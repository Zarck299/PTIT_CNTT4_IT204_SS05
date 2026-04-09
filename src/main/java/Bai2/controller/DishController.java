package Bai2.controller;

import Bai2.common.Dish;
import Bai2.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DishController {
    private final DishService dishService = new DishService();
    @GetMapping("/bai2/dishes")
    public String showDishes(Model model) {
        List<Dish> list = dishService.getAllDishes();
        model.addAttribute("dishList", list);
        return "dish-list";
    }
}
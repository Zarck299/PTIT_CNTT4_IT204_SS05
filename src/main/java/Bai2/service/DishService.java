package Bai2.service;
import Bai2.common.Dish;
import java.util.ArrayList;
import java.util.List;

public class DishService {

    public List<Dish> getAllDishes() {
        List<Dish> list = new ArrayList<>();

        list.add(new Dish(1, "Phở bò", 50000, true));
        list.add(new Dish(2, "Bún chả", 45000, false));
        list.add(new Dish(3, "Cơm tấm", 40000, true));

        return list;
    }
}
package top.zjl.controller;

import org.springframework.web.bind.annotation.*;
import top.zjl.common.ApiResponse;
import top.zjl.enums.DrinkType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zjl
 */
@RestController
@RequestMapping("/drink")
public class DrinkController {
    /**
     * 获取饮料类型
     *
     * @param type 饮料类型
     * @return 饮料信息
     */
    @GetMapping("/{type}")
    public ApiResponse<Map<String, Object>> chooseDrink(@PathVariable String type) {
        try {
            // 将传入的 type 统一转为大写字符
            DrinkType drink = DrinkType.valueOf(type.toUpperCase());
            // 构造返回结果
            Map<String, Object> result = new HashMap<>();
            result.put("name", drink.getLabel());
            result.put("price", drink.getPrice());
            // 返回结果
            return ApiResponse.success("选择成功", result);
        } catch (IllegalArgumentException e) {
            // 输入的参数无效
            return ApiResponse.error("饮料类型无效");
        }
    }
        /**
         * 获取菜单
         */
        @GetMapping("/menu")
        public ApiResponse<List<Map<String, Object>>> getMenu () {
            List<Map<String, Object>> menu = new ArrayList<>();
            for (DrinkType drink : DrinkType.values()) {
                Map<String, Object> item = new HashMap<>();
                item.put("name", drink.getLabel());
                item.put("price", drink.getPrice());
                menu.add(item);
            }
            return ApiResponse.success("菜单获取成功", menu);
        }


    @GetMapping("/order")
    public ApiResponse<Map<String, Object>> orderDrink(@RequestParam String type, @RequestParam int num) {
        try {
            DrinkType drink = DrinkType.valueOf(type.toUpperCase());
            double total = drink.getPrice() * num;
            Map<String, Object> result = new HashMap<>();
            result.put("name", drink.getLabel());
            result.put("num", num);
            result.put("unitPrice", drink.getPrice());
            result.put("totalPrice", total);
            return ApiResponse.success("下单成功", result);
        } catch (IllegalArgumentException e) {
            return ApiResponse.error("饮料类型无效");
        }
    }
}

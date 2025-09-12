package top.zjl.controller;

import org.springframework.web.bind.annotation.*;
import top.zjl.enums.ExpressStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zjl
 */
@RestController
@RequestMapping("/express")
public class ExpressContraller {
    /**
     * 获取快递状态
     * @param status 快递状态
     * @return string
     */
    @GetMapping("/express")
    /**
     * 获取快递状态
     * @param status 快递状态
     * @return string
     */
    public String checkExpressStatus(@PathVariable ExpressStatus status) {
        return  "当前快递状态" +status.getlabel();
    }
    /**
     * 获取所有快递状态
     * @return list
     */
    @GetMapping("/express/statuses")
    public List<Map><String, String> getAllStatus(){
        List<Map<String, String>> list = new ArrayList<>();
        for (ExpressStatus expressStatus : ExpressStatus.values()){
            Map<String, String> map = new HashMap<>();
            item.put("status", Status.name());
            item.put("label", Status.getlabel());
            list.add(item);
        }
        return  list;
    }
    @PostMapping("/express/update)
    public String updateExpress(@RequestParam String orderNo, @RequestParam ExpressStatus status) {
        return "更新成功";
    }
}

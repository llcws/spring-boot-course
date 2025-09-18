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
public class ExpressController {
    /**
     *获取指定快递状态
     * 正确路径：/express/status/{status}（需传入状态值，如 /express/status/SENT）
     */
    @GetMapping("/status/{status}") // 路径添加 {status} 占位符，与@PathVariable对应
    public String checkExpressStatus(@PathVariable ExpressStatus status){
        return "当前快递状态：" + status.getlabel();
    }

    /**
     * 获取所有快递状态
     * 优化后路径：/express/statuses（去掉方法级的 /express 重复前缀）
     */
    @GetMapping("/statuses") // 原路径是 /express/statuses，现在简化为 /statuses
    public List<Map<String,String>> getAllStatuses(){
        List<Map<String,String>> list=new ArrayList<>();
        for(ExpressStatus status : ExpressStatus.values()) {
            Map<String,String> item=new HashMap<>();
            item.put("value",status.name());
            item.put("label",status.getlabel());
            list.add(item);
        }
        return list;
    }

    /**
     * 更新快递状态
     * 优化后路径：/express/update（去掉方法级的 /express 重复前缀）
     */
    @PostMapping("/update") // 原路径是 /express/update，现在简化为 /update
    public String updateExpress(@RequestParam String orderNo, @RequestParam ExpressStatus status){
        // 实际应用会更新数据库
        return "快递单号 " + orderNo + " 状态已更新为：" + status.getlabel();
    }
}

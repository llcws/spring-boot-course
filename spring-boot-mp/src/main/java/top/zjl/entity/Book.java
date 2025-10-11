package top.zjl.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("book") // 映射数据库表
@JsonInclude(JsonInclude.Include.NON_NULL) // 前端展示时，忽略值为null的字段
public class Book {
    /**
     * 主键ID：仅后端生成/使用，前端无需传递（DTO场景忽略输入，VO场景可展示）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * ISBN：图书唯一标识，新增时必填且唯一（DTO场景校验，VO场景展示）
     */
    @NotBlank(message = "ISBN不能为空") // DTO：新增/更新时校验非空
    @Pattern(regexp = "^[0-9-]{10,17}$", message = "ISBN格式不正确（10-17位数字/横杠）") // DTO：格式校验
    private String isbn;

    /**
     * 书名：必填（DTO场景校验，VO场景展示）
     */
    @NotBlank(message = "书名不能为空") // DTO：非空校验
    @Size(max = 200, message = "书名长度不能超过200字符") // DTO：长度校验
    private String title;

    /**
     * 作者：必填（DTO场景校验，VO场景展示）
     */
    @NotBlank(message = "作者不能为空")
    @Size(max = 100, message = "作者名称不能超过100字符")
    private String author;


    /**
     * 库存：后端维护，前端仅在“库存调整”时传递（DTO场景按需校验，VO场景展示）
     */
    @Min(value = 0, message = "库存不能小于0") // DTO：库存调整时校验
    private long stock;

    /**
     * 分类：必填（DTO场景校验，VO场景展示）
     */
    @NotBlank(message = "图书分类不能为空")
    @Size(max = 50, message = "分类名称不能超过50字符")
    private String category;

    /**
     * 状态：1-正常（可借阅），0-已删除（逻辑删除），后端维护（DTO场景忽略输入，VO场景展示）
     */
    @JsonIgnore // DTO/VO场景：隐藏状态字段（前端无需感知“删除”状态，由后端逻辑控制）
    private Integer version = 1; // 默认正常状态

    /**
     * 逻辑删除：1-已删除，0-未删除（默认未删除）
     */
    @TableLogic(value = "0", delval = "1")
    private Integer deleted;

    /**
     * 逻辑恢复删除状态：1-已删除，0-未删除（默认未删除）
     */
    public void restore() {
        this.deleted = 0;
    }
    /**
     * 创建时间：后端自动填充（DTO场景忽略输入，VO场景可展示）
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}

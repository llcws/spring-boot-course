package top.zjl.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import top.zjl.entity.Book;

public interface BookService extends IService<Book> {

    /**
     * 创建新图书
     * @param book 图书实体（作为DTO，包含ISBN、书名、作者等前端输入信息）
     * @return 保存后的图书实体（作为VO，包含自动生成的ID和时间等信息）
     */
    Book createBook(Book book);

    /**
     * 根据ID查询图书
     * @param id 图书ID
     * @return 图书实体（作为VO，仅返回正常状态的图书）
     */
    Book getBookById(Long id);

    /**
     * 分页查询图书
     * @param page 分页参数（当前页、每页条数）
     * @param title 书名模糊查询条件（可选）
     * @param author 作者模糊查询条件（可选）
     * @return 分页图书列表（作为VO集合）
     */
    IPage<Book> getBookPage(Page<Book> page, String title, String author);

    /**
     * 更新图书信息
     * @param book 图书实体（作为DTO，包含待更新的字段）
     * @return 更新后的图书实体（作为VO）
     */
    Book updateBook(Book book);

    /**
     * 调整图书库存
     * @param id 图书ID
     * @param newStock 调整后的库存数量（作为DTO输入）
     * @return 调整后的图书实体（作为VO）
     */
    Book adjustStock(Long id, Integer newStock);

    /**
     * 检查ISBN是否已存在
     * @param isbn 图书ISBN
     * @return true=已存在，false=不存在
     */
    boolean checkIsbnExists(String isbn);

    /**
     * 逻辑删除图书
     * @param id 图书ID
     * @return true=删除成功，false=删除失败
     */
    boolean deleteBook(Long id);

    /**
     * 恢复已删除的图书
     * @param id 图书ID
     * @return 恢复后的图书实体（作为VO）
     */
    Book restoreBook(Long id);
}
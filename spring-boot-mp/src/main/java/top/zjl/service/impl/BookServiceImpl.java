package top.zjl.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import top.zjl.entity.Book;
import top.zjl.exception.BusinessException;
import top.zjl.mapper.BookMapper;
import top.zjl.service.BookService;

import java.time.LocalDateTime;

@Service
public class BookServiceImpl extends ServiceImpl<BookMapper, Book> implements BookService {

    /**
     * 新增图书（Book作为DTO，校验ISBN唯一性）
     */
    @Override
    @Transactional
    public Book createBook(Book book) {
        // 校验ISBN唯一性（整合后的实体类已通过@TableField(unique = true)做数据库唯一约束，此处加业务层校验更友好）
        boolean isIsbnExists = lambdaQuery().eq(Book::getIsbn, book.getIsbn()).exists();
        if (isIsbnExists) {
            throw new BusinessException("ISBN已存在，无法重复新增");
        }
        // 保存图书（状态默认1-正常，无需前端传递）
        book.setVersion(1);
        boolean saved = save(book);
        return saved ? book : null;
    }

    /**
     * 根据ID查询图书（Book作为VO，仅返回正常状态的图书）
     */
    @Override
    public Book getBookById(Long id) {
        return lambdaQuery()
                .eq(Book::getId, id)
                    .eq(Book::getVersion, 1) // 仅查询正常状态（隐藏已删除图书）
                .one();
    }

    /**
     * 分页查询图书（带条件，Book作为VO返回）
     */
    @Override
    public IPage<Book> getBookPage(Page<Book> page, String title, String author) {
        LambdaQueryWrapper<Book> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Book::getVersion, 1) // 仅查正常状态
                .like(StringUtils.hasText(title), Book::getTitle, title) // 书名模糊查询（可选）
                .like(StringUtils.hasText(author), Book::getAuthor, author) // 作者模糊查询（可选）
                .orderByDesc(Book::getCreateTime);

        return page(page, queryWrapper);
    }

    /**
     * 更新图书（Book作为DTO，仅更新正常状态的图书）
     */
    @Override
    @Transactional
    public Book updateBook(Book book) {
        // 校验图书是否存在且状态正常
        Book existBook = lambdaQuery()
                .eq(Book::getId, book.getId())
                .eq(Book::getVersion, 1)
                .one();
        if (existBook == null) {
            throw new BusinessException("图书不存在或已删除，无法更新");
        }
        // 禁止更新ISBN（如需更新，需额外加唯一性校验）
        book.setIsbn(existBook.getIsbn());
        // 更新图书
        boolean updated = updateById(book);
        return updated ? book : null;
    }

    /**
     * 库存调整（Book的stock字段作为DTO输入）
     */
    @Override
    @Transactional
    public Book adjustStock(Long id, Integer newStock) {
        // 校验图书存在且状态正常
        Book book = getBookById(id);
        if (book == null) {
            throw new BusinessException("图书不存在，无法调整库存");
        }
        // 校验库存不能为负
        if (newStock < 0) {
            throw new BusinessException("库存不能小于0");
        }
        // 更新库存
        book.setStock(newStock);
        boolean updated = updateById(book);
        return updated ? book : null;
    }

    @Override
    public boolean checkIsbnExists(String isbn) {
        return lambdaQuery().eq(Book::getIsbn, isbn).exists();
    }

    @Override
    @Transactional
    public boolean deleteBook(Long id) {
        // 校验图书是否存在且状态正常
        Book book = getBookById(id);
        if (book == null) {
            throw new BusinessException("图书不存在或已删除，无法再次删除");
        }
        // 逻辑删除：将deleted字段设置为1
        return update().eq("id", id).set("deleted", 1).update();
    }

    @Override
    @Transactional
    public Book restoreBook(Long id) {
        // 先检查图书是否存在且已被删除
        Book book = lambdaQuery()
                .eq(Book::getId, id)
                .eq(Book::getDeleted, 1)  // 只查找已删除的图书
                .one();

        if (book == null) {
            // 更明确的错误提示
            throw new BusinessException("图书不存在或未被删除，无法恢复");
        }

        // 执行恢复操作
        book.setDeleted(0);
        book.setVersion(book.getVersion() + 1);
        book.setUpdateTime(LocalDateTime.now());

        if (updateById(book)) {
            return book;
        }
        return null;
    }
}

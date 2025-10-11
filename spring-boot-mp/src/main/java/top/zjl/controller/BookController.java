package top.zjl.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import top.zjl.common.ApiResponse;
import top.zjl.entity.Book;
import top.zjl.service.BookService;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    /**
     * 新增图书
     */
    @PostMapping
    public ApiResponse<Book> createBook(@Valid @RequestBody Book book) {
        // 检查ISBN是否已存在
        if (bookService.checkIsbnExists(book.getIsbn())) {
            return ApiResponse.error("ISBN已存在");
        }
        Book savedBook = bookService.createBook(book);
        return savedBook != null ? ApiResponse.success("新增成功", savedBook) : ApiResponse.error("新增失败");
    }

    /**
     * 根据ID查询图书
     */
    @GetMapping("/{id}")
    public ApiResponse<Book> getBookById(@PathVariable @NotNull Long id) {
        Book book = bookService.getBookById(id);
        return book != null ? ApiResponse.success("查询成功", book) : ApiResponse.error("图书不存在");
    }
    /**
     * isbn唯一性检查
     */
    @GetMapping("/check-isbn")
    public ApiResponse<Book> checkIsbnExists(@RequestParam String isbn) {
        boolean exists = bookService.checkIsbnExists(isbn);
        if (exists) {
            Book book = bookService.getOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Book>().eq("isbn", isbn));
            return ApiResponse.success("查询成功", book);
        } else {
            return ApiResponse.error("ISBN号不存在");
        }
    }

    /**
     * 分页查询图书
     */
    @GetMapping("/page")
    public ApiResponse<IPage<Book>> getBookPage(
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size,
            // 可选查询条件：书名、作者（直接用Book字段接收）
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author
    ) {
        Page<Book> page = new Page<>(current, size);
        IPage<Book> bookPage = bookService.getBookPage(page, title, author);
        return ApiResponse.success("分页查询成功", bookPage);
    }

    /**
     * 更新图书
     */
    @PutMapping("/{id}")
    public ApiResponse<Book> updateBook(
            @PathVariable @NotNull Long id,
            @Valid @RequestBody Book book
    ) {
        // 检查图书是否存在
        Book existingBook = bookService.getBookById(id);
        if (existingBook == null) {
            return ApiResponse.error("图书不存在");
        }

        // 检查ISBN是否被其他图书占用（排除当前图书）
        if (!existingBook.getIsbn().equals(book.getIsbn()) && bookService.checkIsbnExists(book.getIsbn())) {
            return ApiResponse.error("ISBN已存在");
        }

        book.setId(id); // 确保更新的是指定ID的图书
        Book updatedBook = bookService.updateBook(book);
        return updatedBook != null ? ApiResponse.success("更新成功", updatedBook) : ApiResponse.error("更新失败");
    }

    /**
     * 库存调整
     */
    @PatchMapping("/{id}/stock")
    public ApiResponse<Book> adjustStock(
            @PathVariable @NotNull Long id,
            @Valid @RequestBody Book book
    ) {
        // 检查图书是否存在
        Book existingBook = bookService.getBookById(id);
        if (existingBook == null) {
            return ApiResponse.error("图书不存在");
        }

        // 调用服务层调整库存
        Book adjustedBook = bookService.adjustStock(id, Math.toIntExact(book.getStock()));
        return adjustedBook != null ? ApiResponse.success("库存调整成功", adjustedBook) : ApiResponse.error("调整失败");
    }

    /**
     * 逻辑删除图书
     */
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteBook(@PathVariable @NotNull Long id) {
        boolean deleted = bookService.deleteBook(id);
        return deleted ? ApiResponse.success("删除成功") : ApiResponse.error("删除失败");
    }

    /**
     * 逻辑恢复已删除的图书
     */
    @PatchMapping("/{id}/restore")
    public ApiResponse<Book> restoreBook(@PathVariable @NotNull Long id) {
        // 调用服务层恢复图书（将deleted字段从1恢复为0）
        Book restoredBook = bookService.restoreBook(id);
        return restoredBook != null ? ApiResponse.success("图书恢复成功", restoredBook) : ApiResponse.error("恢复失败或图书不存在");
    }
}

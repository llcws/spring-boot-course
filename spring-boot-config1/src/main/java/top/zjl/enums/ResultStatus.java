package top.zjl.enums;

/**
 *
 * @AUTHOR: zjl
 * @DATE: 2022/1/10
 */
public enum ResultStatus {
    SUCCESS("发送成功"), FAIL("失败");

    private final String info;
    ResultStatus(String info) {
        this.info = info;
    }
    public String getInfo() {
        return info;
    }
}

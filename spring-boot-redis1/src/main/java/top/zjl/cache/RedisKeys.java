package top.zjl.cache;
/**
 * @ClassName RedisKeys
 * @Description: TODO
 * @Author zjl
 * @Date 2021/5/19
 * @Version 1.0
 **/
public class RedisKeys {
    /**
     * 验证码 Key
     */
    public static String getSmsKey(String phone) {
        return "sms:captcha:" + phone;
    }
}

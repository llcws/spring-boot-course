package top.zjl.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.concurrent.ThreadLocalRandom;

/**
 * @ClassName CommonUtils
 * @Description: TODO
 * @Author zjl
 * @Date 2021/5/19
 * @Version 1.0
 **/
public class CommonUtils {
    public static boolean checkPhone(String phone) {
        if (phone==null || phone.length()!=11){
            return false;
        }
        String regex="^1[3-9]\\d{9}$";
        Pattern pattern=Pattern.compile(regex);
        Matcher matcher=pattern.matcher(phone);
        return matcher.matches();
    }
    public static int generateCode(){
        return ThreadLocalRandom.current().nextInt(1000,9999);
    }
}
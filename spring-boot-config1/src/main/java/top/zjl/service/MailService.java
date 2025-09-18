package top.zjl.service;

import top.zjl.enums.ResultStatus;
import top.zjl.model.Mail;

/**
 * @Description: 邮件服务
 * @Author: zjl
 * @Date: 2021/1/27
 */
public interface MailService {
    /**
     * 发送简单邮件
     * @param mail
     */
    ResultStatus sendSimpleMail(Mail mail);
    /**
     * 发送HTML邮件
     * @param mail
     */
    ResultStatus sendHtmlMail(Mail mail);
}

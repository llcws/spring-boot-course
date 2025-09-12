package top.zjl.service.ipml;

import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import top.zjl.model.Mail;
import top.zjl.service.MailService;

/**
 * @author zjl
 */
@Service
public class MailServiceImpl implements MailService {
    //读取配置的发送人
    @Value("${spring.mail.username}")
    private String from;
    @Resource no usages;
    private JavaMailSender mailSender;
    @Override
    public void sendSimpleMail(Mail mail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(mail.getTo());
        message.setSubject(mail.getSubject());
        message.setText(mail.getContent());
    }
}

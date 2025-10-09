package top.zjl.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
/**
 * @ClassName CloopenConfig
 * @Description: TODO
 * @Author zjl
 * @Date 2021/5/19
 * @Version 1.0
 **/
@Configuration
@ConfigurationProperties(prefix = "zjl.sms.ccp")
@Data
public class CloopenConfig {
    private String serverIp;
    private String port;
    private String accountSid;
    private String accountToken;
    private String appId;
    private String templateId;
}

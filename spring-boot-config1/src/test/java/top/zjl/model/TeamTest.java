package top.zjl.model;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Slf4j
public class TeamTest {  // 添加public修饰符
    @Resource
    private Team team;

    @Test
    public void testTeam() {
        // 记录团队创建成功的日志信息
        log.info("团队创建成功");

        // 验证团队名称是否为"Web2班"
        assertEquals("Web2班", team.getName());

        // 验证团队队长是否为"zjl"
        assertEquals("zjl", team.getLeader());
    }
}

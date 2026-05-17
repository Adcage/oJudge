package commenTest;

import com.oJudge.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
@Slf4j
public class testMybatis {
    @Resource
    private UserMapper userMapper;

    @Test
    public void test() {
    }

}

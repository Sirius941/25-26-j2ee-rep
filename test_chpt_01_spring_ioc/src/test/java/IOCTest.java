import com.fjnu.model.Computer;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.util.Assert;

/**
 * @desc:
 * @author: Ping
 * @date: 2025/9/12 0:41
 */

public class IOCTest {
    @Test
    public void test01() {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        Computer computer = context.getBean("computer", Computer.class);
        Computer computer2 = context.getBean("computer2", Computer.class);
        Computer computer3 = context.getBean("computer2", Computer.class);
//        Computer computer3 = context.getBean("computer3", Computer.class);
        Assert.notNull(computer, "computer is null");
        Assert.notNull(computer2, "computer2 is null");
        Assert.state(computer2 == computer3, "computer2 is not same");
    }
}

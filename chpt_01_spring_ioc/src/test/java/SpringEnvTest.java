import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.util.Assert;

/**
 * @desc:
 * @author: Ping
 * @date: 2025/9/5 9:50
 */

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = SpringConfig.class)
public class SpringEnvTest {
    Log log = LogFactory.getLog(SpringEnvTest.class);

    /**
     * applicationContext  : IOC容器
     */
    @Autowired
    ApplicationContext ctx ;

    @Test
    public void testSpringEnv() {
        // test ctx is not null
        Assert.state(ctx == null, "ctx is not null");
        log.info("The logger does work !");

    }
}

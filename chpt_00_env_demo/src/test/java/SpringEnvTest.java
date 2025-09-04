import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.util.Assert;

/**
 * @desc:
 * @author: Ping
 * @date: 2025/9/4 23:31
 */

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes={SpringConfig.class})
public class SpringEnvTest {
    Log log = LogFactory.getLog(SpringEnvTest.class);
    @Test
    public void envTest() {
        log.info("start to test") ;
        Assert.state(true, "The test was finished successfully.");

    }
}

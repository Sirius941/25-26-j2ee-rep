import com.fjnu.model.CPU;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * @desc:
 * @author: Ping
 * @date: 2025/9/11 22:11
 */

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = {SpringConfig.class})
public class DataTest {
    @Test
    public void testData() {
        System.out.println("hello world");
        CPU cpu = new CPU() ;
        cpu.setBrand("i7-10700K");
        System.out.println(cpu);
    }
}

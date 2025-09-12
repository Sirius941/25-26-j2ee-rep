import com.fjnu.teaching.Course;
import com.fjnu.teaching.Teacher;
import com.fjnu.teaching.Teaching;
import com.fjnu.teaching.TeachingDao;
import org.junit.Test;

/**
 * @desc:
 * @author: Ping
 * @date: 2025/9/12 9:06
 */

public class LombokTest {
    @Test
    public void testData() {

        Teacher teacher = new Teacher() ;
        teacher.setId("1");
        teacher.setName("张三");
        System.out.println(teacher.toString());


    }


}

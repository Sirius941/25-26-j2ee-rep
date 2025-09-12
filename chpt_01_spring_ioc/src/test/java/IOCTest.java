import com.fjnu.teaching.Course;
import com.fjnu.teaching.Teacher;
import com.fjnu.teaching.TeachingService;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.util.Assert;

/**
 * @desc:
 * @author: Ping
 * @date: 2025/9/12 9:22
 */

public class IOCTest {

    @Test
    public void testIoC() {
        /**
         * 创建 ioc 容器
         */
        ApplicationContext ctx =
                new ClassPathXmlApplicationContext
                        ("applicationContext.xml");
        /**
         * 从 ioc 容器中获取 bean
         */
        TeachingService teachingService = ctx.
                getBean("teachingService", TeachingService.class);

        Assert.state(teachingService != null,
                "teachingService is null") ;
        Teacher teacher = ctx.getBean("teacher", Teacher.class);
        Course course = ctx.getBean("course", Course.class);
        teachingService.startCourse(teacher, course);




    }
}

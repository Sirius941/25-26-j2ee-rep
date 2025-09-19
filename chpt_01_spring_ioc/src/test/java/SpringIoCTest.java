import com.fjnu.config.SpringIocConfig;
import com.fjnu.teaching.Course;
import com.fjnu.teaching.SpringConfig;
import com.fjnu.teaching.Teacher;
import com.fjnu.teaching.TeachingService;
import org.junit.Ignore;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringIoCTest {

    @Test
    public void testAnnotationBasedConfig() {

        ApplicationContext ctx = new ClassPathXmlApplicationContext(
                "annotation_based_applicationContext.xml") ;
        // by name and type
        Teacher teacher = ctx.getBean("teacher", Teacher.class) ;
        // by type
        Course course = ctx.getBean(Course.class) ;

        TeachingService teachingService = ctx.getBean(TeachingService.class) ;

        teachingService.startCourse(teacher,course) ;


    }
    @Test
    public void testJavaConfig() {

        ApplicationContext ctx = new AnnotationConfigApplicationContext(SpringIocConfig.class) ;
        Teacher teacher = ctx.getBean("teacher", Teacher.class) ;
        // by type
        Course course = ctx.getBean(Course.class) ;

        TeachingService teachingService = ctx.getBean(TeachingService.class) ;

        teachingService.startCourse(teacher,course) ;



    }



}

import org.springframework.debug.component.A;
import org.springframework.debug.component.B;
import org.springframework.debug.config.AppConfig;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MyTest {
	@Test
	public void test() {
		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext();
		applicationContext.register(AppConfig.class);
		applicationContext.refresh();
		A bean = applicationContext.getBean(A.class);
		B bean1 = applicationContext.getBean(B.class);
		System.out.println();

	}
}

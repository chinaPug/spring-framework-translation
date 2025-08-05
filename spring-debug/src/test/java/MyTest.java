import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.support.DefaultSingletonBeanRegistry;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.debug.config.AppConfig;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.lang.reflect.Field;
import java.util.Map;

public class MyTest {
	@Test
	public void test() throws NoSuchFieldException, IllegalAccessException {
		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext();
		applicationContext.register(AppConfig.class);
		applicationContext.refresh();
//		Field beanFactoryField = GenericApplicationContext.class.getDeclaredField("beanFactory");
//		beanFactoryField.setAccessible(true);
//		BeanFactory beanFactory = (BeanFactory)beanFactoryField.get(applicationContext);
//		Field singletonObjectsField = DefaultSingletonBeanRegistry.class.getDeclaredField("singletonObjects");
//		singletonObjectsField.setAccessible(true);
//		Map<String, Object> singletonObjects = (Map<String, Object>)singletonObjectsField.get(beanFactory);
		System.out.println();
//		Object bean = applicationContext.getBean("myFactoryBean");
//		System.out.println(bean==null);
	}
}

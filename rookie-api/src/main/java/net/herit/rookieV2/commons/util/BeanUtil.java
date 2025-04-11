package net.herit.rookieV2.commons.util;

import org.springframework.context.ApplicationContext;

import net.herit.rookieV2.commons.context.ApplicationContextProvider;

public class BeanUtil {

	private BeanUtil() {
		throw new IllegalAccessError();
	}
	
	public static Object getBean(String beanId) {
        ApplicationContext applicationContext = ApplicationContextProvider.getApplicationContext();
        
        if( applicationContext == null ) {
            throw new NullPointerException("Spring의 ApplicationContext init fail");
        }

        return applicationContext.getBean(beanId);
	}
	
	
}

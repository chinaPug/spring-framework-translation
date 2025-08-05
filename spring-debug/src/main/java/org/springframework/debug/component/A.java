package org.springframework.debug.component;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class A {
    @Autowired
    private B b;

    public void ASay(){
    }
	@PostConstruct
	public void init(){
		System.out.println("A init");
	}
}

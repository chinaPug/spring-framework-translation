package org.springframework.debug.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class B {
    @Autowired
    private A a;


    public void BSay() {
    }
}

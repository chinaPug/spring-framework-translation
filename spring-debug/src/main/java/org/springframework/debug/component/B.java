package org.springframework.debug.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class B {
    @Autowired
    private A a;

	@Autowired
	private C c;
    public void BSay() {
    }
}

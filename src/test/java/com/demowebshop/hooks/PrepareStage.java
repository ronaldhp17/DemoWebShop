package com.demowebshop.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class PrepareStage {
    @Before()
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After()
    public void cleanUp() {
        OnStage.drawTheCurtain();
    }
}

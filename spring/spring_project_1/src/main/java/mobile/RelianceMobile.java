package mobile;

import sim.Sim;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class RelianceMobile {

    private Sim r;

    public RelianceMobile(Sim r) {
        this.r = r;
    }

    public void startMobile() {
        System.out.println("Welcome to Reliance Mobile");
        r.startSim();
    }
}


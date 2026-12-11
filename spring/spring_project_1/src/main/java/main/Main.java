package main;

import mobile.RelianceMobile;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("bean.xml");

        RelianceMobile mobile =
                context.getBean("mobile", RelianceMobile.class);

        mobile.startMobile();
    }
}


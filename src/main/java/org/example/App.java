package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("javaconfig.xml");
        //System.out.println( "Hello World!" );
        //Engine e=new Engine();
        //e.startEngine();
//        Engine en=(Engine) context.getBean("st1");
//        en.eng();
        Bike b=context.getBean(Bike.class);
//        b.ride();
//        b.setAge(25);
//        b.setRoll(300);
//       System.out.println(b.getAge()+" "+b.getRoll());
//        Bike bk=(Bike) context.getBean("st3");
//        bk.startbike();
        b.work();
    }
}

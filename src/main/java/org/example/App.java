package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
//       XML Configuration - only Constructor and field Injection
 /*       ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Student student = applicationContext.getBean("student", Student.class);
        System.out.println(student);
*/

//        Java Configuration - Field,Constructor,Setters injections
//        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        Student student = context.getBean("student", Student.class);
//        student.setId(21);
//        student.setName("Sonu");
//        student.setAddress(new Address("Mysore"));
//        System.out.println(student);

        //        Annotation Configuration - Field using @Value or giving directly,Constructor,Setters injections
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Student student = context.getBean("student", Student.class);
        //Setters Injections
//        student.setId(21);
//        student.setName("Sonu");
//        student.setAddress(new Address("Mysore"));
        System.out.println(student);

    }
}

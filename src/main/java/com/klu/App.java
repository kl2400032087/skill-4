package com.klu;
import org.springframework.context.applicationContext;
import org.springframework.context.support.ClassPathXmlapplicationContext;
public class App {
public static void main(String[] args) {
   applicationContext context =
                new ClassPathXmlapplicationContext("applicationContext.xml");
  Student student = (Student) context.getBean("student");
// IMPORTANT: call display(), do NOT use println(student)
        student.display();
    }
}

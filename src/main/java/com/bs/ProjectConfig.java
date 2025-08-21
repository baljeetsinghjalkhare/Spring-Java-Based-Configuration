//java based configuration

package com.bs;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
@Configuration
@ComponentScan(basePackages="com.bs")
public class ProjectConfig {	
@Bean
public Employee e1()
{
Employee emp=new Employee();
emp.setEno(1001);
emp.setName("xyz");
//emp.setAddress(address());

Set<String> emails=new HashSet<>();
emails.add("abc@gmail.com");
emails.add("xyz@email.com");
emp.setEmails(emails);

List<String> hobbies=Arrays.asList("cricket","dancing","Singing");//Immutable (fixed)
// hobbies.add(1,"drawing");
/*List<String> hobbies=new ArrayList<>();
hobbies.add("cricket");
hobbies.add("Spritual-Content");
hobbies.add("dancing");
hobbies.add("Singing");*/
emp.setHobbies(hobbies);

/*
 * List<Project> projects=Arrays.asList(new Project("111","banking project"),new
 * Project("222","insurance Project"));//Immutable (fixed)
 */ 
  List<Project> projects=new ArrayList<>(); projects.add(new
 Project(111,"banking project")); projects.add(new
 Project(222,"insurance Project"));
 
emp.setProjects(projects);


Map<String,Address> addresses=new HashMap<>();
addresses.put("temporary", new Address(555,"abroad","indore"));
addresses.put("parmanent", new Address(555,"abroad","bhopal"));
emp.setAddresses(addresses);



return emp;
}

/*
 * @Bean //replace this with @Component  [Sterio annotation]
 * public MyCountry mycountry() //if i use this so i need too comment the
 * MyCountry Class @Component Annotation(its not sterio type annotation) {
 * return new MyCountry(10,"acb"); }
 */

@Bean
public Address address()
{
	return new Address(1015,"xyz-road","delhi");
}

}

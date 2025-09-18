package com.sai.sbeans;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("marriage")
@PropertySource("com/sai/commons/info.properties")
public class MarriageCondition 
{
	@Value("${marriage.id}")
	private Integer id;
	@Value("${marriage.name}")
	private String name;
	@Value("${marriage.age}")
	private Integer age;
	@Value("${marriage.location}")
	private String location;
	@Value("${marriage.type}")
	private String type;
	
	private LocalDateTime dateAndTime;
	
	
	public MarriageCondition()
	{
		System.out.println("MarriageCondition():: 0 - param constructor");
	}
	
	@PostConstruct // Initilization logic
	public void customInIT()
	{
		System.out.println("MarriageCondition.customInIT()");
		if(name==null || id<=0 || age<=0 || location == null || type == null)
			 new IllegalArgumentException("Invalid values enter valid values");
		else
			System.out.println(dateAndTime.now());
	}
	// b method
	public String checkingEligibility()
	{
		if(age>=23)
			return name+" your age is "+age+" so, you are eligible to "+type+" marriage "+ " in "+location+" location at "+dateAndTime.now();
		else
			return name+" your age is "+age+" so, you are not eligible to "+type+" marriage "+" in "+location+" location at "+dateAndTime.now();
	}
	@PreDestroy
	public void customDestory()
	{
		System.out.println("MarriageCondition.customDestory()");
		name = null;
		id = null;
		age = null;
		location = null;
		type = null;
		dateAndTime  = null;
	}
}

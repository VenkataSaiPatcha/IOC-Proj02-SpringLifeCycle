package com.sai.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.config.AppConfig;
import com.sai.sbeans.MarriageCondition;

public class MarriageEligibilityTest 
{
	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		MarriageCondition condition =ctx.getBean("marriage",MarriageCondition.class);
		try
		{
		String result = condition.checkingEligibility();
		System.out.println(result);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}

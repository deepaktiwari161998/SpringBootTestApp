package com.fss.SpringBootTestApp.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MsgRunner implements CommandLineRunner {
	
	    @Override
		public void run( String... args ) throws Exception  {
	    	System.out.println("Welcome to SpringBoot App!");
	    	System.out.println("Welcome to SpringBoot Git!");
	    	
			
		
	}

}

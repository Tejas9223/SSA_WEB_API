package com.example.service;

import org.springframework.stereotype.Service;

@Service
public class SsaService {
	
	public String fetchStateName(String ssn)
	{
		String stateName = null;
		
		if(ssn.startsWith("4"))
		{
			stateName = "Maharashtra";
		}
		else if(ssn.startsWith("5"))
		{
			stateName = "Karnataka";
		} 
		else if(ssn.startsWith("6"))
		{
			stateName = "Kerala";
		}
		else if(ssn.startsWith("7"))
		{
			stateName = "Madhya Pradesh";
		} else
		{
			stateName = "Invalid SSN";
		}
		return stateName;
	}
}

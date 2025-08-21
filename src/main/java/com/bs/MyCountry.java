package com.bs;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class MyCountry {
private String name;
private int isd;

public MyCountry(int isd,String name)
{
	this.isd=isd;
	this.name=name;
}
public MyCountry()
{
	name="india";
	isd=125;
}
}

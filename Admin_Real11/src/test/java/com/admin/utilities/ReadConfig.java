package com.admin.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {
	
Properties pro;
	
	//call Constructor
	public ReadConfig()
	{
		File src = new File("./Configuration/config.properties"); //location of Config property
		
		try {
			FileInputStream fis = new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);
			
		} catch (Exception e) {
			
			System.out.println("Exception is ="+e.getMessage());
	    } 
		
	}
	
	public String getApplicationURL()
	{
		String url = pro.getProperty("baseURL");
		return url;
	}
	
	public String getEmailAddress()
	{
		String email =pro.getProperty("email");
		return email;
				
	}
	
	public String getPassword()
	{
		String password = pro.getProperty("password");
		return password;
	}
	
	public String getMobileNumber()
	{
		String mobileNo = pro.getProperty("mobileNo");
		return mobileNo;
	}
	
	public String getOTPNumber()
	{
		String otpNumber = pro.getProperty("OTPCode");
		return otpNumber;
	}
	public String getReferralCode()
	{
		String ReferralCode = pro.getProperty("ReferralCode");
		return ReferralCode;
	}
	
	////for posite and negative test case
	public String getInvalidEmailAddress()
	{
		String invalidEmail =pro.getProperty("invalidEmail");
		return invalidEmail;
				
	}
	
	public String getInvalidPassword()
	{
		String wrongPassword = pro.getProperty("wrongPassword");
		return wrongPassword;
	}
	
	public String getEditFirstName() {
		
		String editName = pro.getProperty("editName");
		return editName;
	}
/*	public String getChromePath()
	{
		String chromepath = pro.getProperty("chromepath");
		return chromepath;
	} 
	
	public String getFirefoxPath()
	{
		String firefoxpath = pro.getProperty("firefoxpath");
		return firefoxpath;
	} */

	public String getBrowser()
	{
		String value = pro.getProperty("browser");

		if(value!=null)
			return value;
		else
			throw new RuntimeException("url not specified in config file.");

	}


}

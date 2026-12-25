package utility;

import com.github.javafaker.Faker;

public class RandomDataUtility {

	Faker f=new Faker();
	
	public String generateRandomUserName()
	{
		return f.name().username();
	}
	public String generateRandomPassword()
	{
		return f.internet().password();
	}
	public String generateFullName()
	{
		return f.name().fullName();
	}
	public String generateEmail()
	{
		return f.internet().emailAddress();
	}
	public String generatePhoneNumber()
	{
		return f.phoneNumber().cellPhone();
	}
}

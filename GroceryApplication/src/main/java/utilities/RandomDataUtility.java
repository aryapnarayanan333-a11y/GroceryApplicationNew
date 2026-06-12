package utilities;


import com.github.javafaker.Faker;

public class RandomDataUtility {
	
	Faker fr=new Faker();



public String generateUsername()
{
	return fr.name().username();
}

public String generateRandomPassword()
{
	return fr.internet().password();
}


public String generateFullName()
{
	return fr.name().fullName();
}

public String generateEmailID()
{
	return fr.internet().emailAddress();
	}

public String generateRandomPhoneNumber()
{
	return fr.phoneNumber().cellPhone();
	}

}

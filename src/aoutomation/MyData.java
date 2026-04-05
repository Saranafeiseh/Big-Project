package aoutomation;

import java.util.Random;

public class MyData {
Random  rand=new Random();
//Your Personal Details


String []firstNames= {"sara","lana","ramez","salma","haneen","lara"};
String []LastNames= {"ali","masud","osama","khaleel","moneer","moaaz"};
int randomindexforfirstNames=rand.nextInt(firstNames.length);
int randomindexforLastNames=rand.nextInt(LastNames.length);
int randomnumberfortheEmail=rand.nextInt(19845);
String domain="@gmail.com";
String TheFirstName=firstNames[randomindexforfirstNames];
String  TheLastNam=LastNames[randomindexforLastNames];
String TheEmail=TheFirstName+TheLastNam+randomnumberfortheEmail+domain;
String Telephone="0798865434";
String Fax="123456";
//Your Address
String Company="solution company";
String Address="amman";
int selectStaterandomindex=rand.nextInt(1,10);
String thezipcod="123";
String loginName=TheFirstName+TheLastNam+randomnumberfortheEmail;
String Password="pa$$word";
String ExpectedMessage="YOUR ACCOUNT HAS BEEN CREATED!";
String Expectedlogoutmessage="You have been logged off your account. It is now safe to leave the computer.";
String ExpectedMessageLOgin="Welcome back "+TheFirstName;	
}
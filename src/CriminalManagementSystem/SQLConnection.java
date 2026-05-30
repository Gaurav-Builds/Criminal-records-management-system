package CriminalManagementSystem;

import java.sql.Connection;  
import java.sql.DriverManager;
class SQLConnection
{  
	public static void main(String args[])
	{  
		try{  
			Class.forName("com.mysql.cj.jdbc.Driver"); 
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/CriminalApplication","root","");  
            System.out.println("Connection Successfull"); 
          }
		catch(Exception e)
		{ 
			System.out.println(e); 
		}  
	}  
}  
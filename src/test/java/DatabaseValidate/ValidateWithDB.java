package DatabaseValidate;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class ValidateWithDB {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		String expectedData="Aarati";
		Boolean flag=false;
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		Connection conn = DriverManager.getConnection("path" , "un" , "pwd");
		Statement st = conn.createStatement();
		ResultSet result = st.executeQuery("query");
		
		while(result.next())
		{
			String actData=result.getString(2);
			if(actData.equals(expectedData))
			{
				flag=true;
				System.out.println(expectedData + "is available");
				
			}
			if(flag==false)
			{
				System.out.println(expectedData +"is not available");
			}
		}
		conn.close();
	}

}

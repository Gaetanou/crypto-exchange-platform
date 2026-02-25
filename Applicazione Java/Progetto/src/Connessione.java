import java.sql.*;

class Connessione {
	public static void main(String args[]) throws Exception {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url = "jdbc:mysql://localhost:3306/db_cryptoexchange";
			Connection con = DriverManager.getConnection(url, "root", "root");
			
			System.out.println("Connessione OK \n");
			con.close();
		}
		catch (ClassNotFoundException e) {
			System.out.println("DB driver not found \n");
			System.out.println(e);
		}
		catch(Exception e) {
			System.out.println("Connessione Fallita \n");
			System.out.println(e);
		}
	}
}


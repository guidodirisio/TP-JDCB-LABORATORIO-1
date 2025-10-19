package datos;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String DB_DRIVER = "org.h2.Driver";
    private static final String DB_URL = "jdbc:h2:tcp://localhost/~/test";
    private static final String DB_USER = "sa";
    private static final String DB_PASS = "";

    /*public static Connection connect() {
        Connection c = null;
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException e){
            e.printStackTrace();
            System.exit(0);
        }
        try {
            String url = "jdbc:h2:tcp://localhost//{DIR}/turnos";
            url = url.replace("{DIR}", getDirectorioBase());

            c = DriverManager.getConnection(url, DB_USER, DB_PASS);

            c.setAutoCommit(false);

        } catch (SQLException e) {
            e.printStackTrace();
            System.exit(0);
        }
        return c;
    }*/


	public static Connection connect() {
		Connection c = null;
		try {
			Class.forName(DB_DRIVER);
		} catch (ClassNotFoundException e){
			e.printStackTrace();
			System.exit(0);
		}
		try {
			c = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
			c.setAutoCommit(false);
		} catch (SQLException e) {
			e.printStackTrace();
			System.exit(0);
		}
		return c;
	}

	private static String getDirectorioBase() {
		File currDir = new File("h2/baseDeDatos/");
		return currDir.getAbsolutePath();
	}

	public static String obtenerUbicacionBase() {
		String url = "jdbc:h2:tcp://localhost//{DIR}/ejemplo";
		url = url.replace("{DIR}", getDirectorioBase());
		return url;
	}




    /*/ ... (el resto de la clase está perfecta) ...
    private static String getDirectorioBase(){
        File currDir = new File("h2/turnera/");
        return currDir.getAbsolutePath();
    }

    public static String obtenerUbicacionBase(){
        String url = "jdbc:h2:tcp://localhost//{DIR}/turnos";
        url =url.replace("{DIR}",getDirectorioBase());
        return url;
    }*/
}

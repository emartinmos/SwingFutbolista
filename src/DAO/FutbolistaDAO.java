package DAO;

// BBDD karpetan dauden klaseak erabili ahal izateko

import java.sql.Connection; // DDBB kudeatzeko behar diren liburutegiak
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import model.Futbolista;

public class FutbolistaDAO {

	public ArrayList<Futbolista> getFutbolistak() {
		ArrayList<Futbolista> futbolistaList = new ArrayList<>();

		try (Connection con = DbConnection.getConnection();

				Statement st = con.createStatement();
				ResultSet resultSet = st.executeQuery("SELECT * FROM futbolistas;")) {
			while (resultSet.next()) {
				Futbolista fut = new Futbolista();
				fut.setNan(resultSet.getString("dni"));
				fut.setIzena(resultSet.getString("nombre"));
				fut.setAbizena(resultSet.getString("apellido"));
				fut.setSoldata(resultSet.getInt("salario"));
				fut.setIdTaldea(resultSet.getInt("idEquipo"));
				futbolistaList.add(fut);
			}

		} catch (SQLException e) {
			System.err.println("getFutbolistak metodoan errorea: " + e.getMessage());
		}

		return futbolistaList;
	}

	// Metodo en FutbolistaDAO para buscar por NAN
    public Futbolista getFutbolistaByDNI(String nanDatoa) {
        
        Futbolista jokalaria = null; // Empezamos asumiendo que no existe (null)
        
        // Es MUY recomendable usar PreparedStatement cuando filtramos por datos del usuario (el NAN)
        String kontsulta = "SELECT * FROM futbolistas WHERE dni = ?"; 
        
        try (Connection con = DbConnection.getConnection();
             java.sql.PreparedStatement pst = con.prepareStatement(kontsulta)) {
             
            // Metemos el NAN en la interrogación de la consulta
            pst.setString(1, nanDatoa);
            
            try (ResultSet resultSet = pst.executeQuery()) {
                // Si la consulta encuentra un resultado (if en vez de while, porque el NAN es único)
                if (resultSet.next()) {
                    jokalaria = new Futbolista();
                    
                    // ADAPTAR: Pon aquí los nombres exactos de las columnas de tu base de datos
                    jokalaria.setNan(resultSet.getString("dni"));
                    jokalaria.setIzena(resultSet.getString("nombre"));
                    jokalaria.setAbizena(resultSet.getString("apellido"));
                    jokalaria.setSoldata(resultSet.getDouble("salario"));
                    jokalaria.setIdTaldea(resultSet.getInt("idEquipo"));
                }
            }

        } catch (SQLException e) {
            System.err.println("getFutbolistaByDNI metodoan errorea: " + e.getMessage());
            e.printStackTrace();
        }

        // Devolvemos el objeto Futbolista (o null si no lo encontró)
        return jokalaria;
    }
	public void addFutbolista(Futbolista fut) {
		String kontsulta = "Insert Into futbolistas (dni, nombre, apellido, salario, idEquipo) VALUES ('" + fut.getNan()
				+ "','" + fut.getIzena() + "','" + fut.getAbizena() + "','" + fut.getSoldata() + "','"
				+ fut.getIdTaldea() + "')";

		try (Connection con = DbConnection.getConnection(); Statement st = con.createStatement()) {

			st.executeUpdate(kontsulta);

			System.out.println("Futbolista Datu Basean sartuta!");

		} catch (SQLException e) {
			System.err.println("addFutbolistak metodoan errorea: " + e.getMessage());
		}
	}
}

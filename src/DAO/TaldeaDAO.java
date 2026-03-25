package DAO; // DDBB karpetan dauden klaseak erabili ahal izateko

import java.sql.Connection;    // DDBB kudeatzeko behar diren liburutegiak
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import model.Taldea;

public class TaldeaDAO {


    // 2. Taldeak ikusi
    // Taldea taulan dauden futbolisten datuak ateratzen ditu.
    public ArrayList<Taldea> getTaldeak() {
        ArrayList<Taldea> taldeaList = new ArrayList<>();

        // Try-with-resources automatikoki itxi egiten du Connection, Statement eta ResultSet
        try (Connection con = DbConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet resultSet = st.executeQuery("SELECT * FROM equipos;")) {

            while (resultSet.next()) {
                Taldea talde = new Taldea();
                talde.setIdTaldea(resultSet.getInt("idEquipo"));
                talde.setIzena(resultSet.getString("nombre"));
                talde.setHerria(resultSet.getString("ciudad"));
                taldeaList.add(talde);
            }

        } catch (SQLException e) {
            System.err.println("getTaldeak metodoan errorea: " + e.getMessage());
            e.printStackTrace(); // Errorea gertatu dela adierazten du
        }

        return taldeaList;
    }
    public void addTaldea(Taldea t) {
		String kontsulta = "Insert Into equipos (idEquipo, nombre, ciudad) VALUES ('" + t.getIdTaldea()
				+ "','" + t.getIzena() + "','" + t.getHerria() + "'"+")";
		
		try (Connection con = DbConnection.getConnection();Statement st = con.createStatement();) {
			st.executeUpdate(kontsulta);
			System.out.println("Taldea Datu Basean saartuta!");
		} catch (SQLException e) {
			System.err.println("addTaldea metodoan errorea: " + e.getMessage());
		}
	}
}

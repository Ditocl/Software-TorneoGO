package cl.welli.torneogo.dao;

import cl.welli.torneogo.db.DBConnect;
import cl.welli.torneogo.model.Organizador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrganizadorDAOMySQL implements OrganizadorDAO {

    public Organizador getOrganizador(String correo, String clave) throws SQLException {
        String sqlClave = "SELECT * FROM ORGANIZADOR WHERE correo_org = ?";
        try (Connection con = DBConnect.getDB();
             PreparedStatement ps = con.prepareStatement(sqlClave)) {
            ps.setString(1, correo);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {return null;}
            String id_org = rs.getString("id_org");
            String nombre_org = rs.getString("nombre_org");
            String correo_org = rs.getString("correo_org");
            String clave_org = rs.getString("clave_org");
            return new Organizador(id_org, nombre_org, correo_org, clave_org);
        }
    }
}

package cl.welli.torneogo.dao;

import cl.welli.torneogo.db.DBConnect;
import cl.welli.torneogo.model.Organizador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrganizadorDAOMySQL implements OrganizadorDAO{
    @Override
    public Organizador login(String correo, String clave) throws SQLException {
        String sqlClave = "SELECT clave_org FROM ORGANIZADOR WHERE correo_org = ?";
        try (Connection con = DBConnect.getDB();
             PreparedStatement ps = con.prepareStatement(sqlClave)) {
            ps.setString(1, correo);
            ResultSet rs = ps.executeQuery();
            rs.next();
            String clave_db = rs.getString("clave_org");
            if (clave.equals(clave_db)) {

            } else {
                throw new SQLException("Clave inválida");
            }
        }
        return null;
    }
}

package cl.welli.torneogo.dao;

import cl.welli.torneogo.model.Organizador;

import java.sql.SQLException;

public interface OrganizadorDAO {
    Organizador login(String correo, String clave) throws SQLException;
}

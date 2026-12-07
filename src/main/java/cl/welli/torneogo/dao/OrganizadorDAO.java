package cl.welli.torneogo.dao;

import cl.welli.torneogo.model.Organizador;

import java.sql.SQLException;

public interface OrganizadorDAO {
    public Organizador getOrganizador(String correo, String clave) throws SQLException;
}

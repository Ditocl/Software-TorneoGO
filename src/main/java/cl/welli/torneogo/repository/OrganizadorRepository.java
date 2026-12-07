package cl.welli.torneogo.repository;

import cl.welli.torneogo.dao.OrganizadorDAO;
import cl.welli.torneogo.dao.OrganizadorDAOMySQL;
import cl.welli.torneogo.model.Organizador;

import java.sql.SQLException;

public class OrganizadorRepository {
    private final OrganizadorDAOMySQL OrgDAO = new OrganizadorDAOMySQL();

    public Organizador inicioSesion(String correo, String clave) throws Exception {
            Organizador org = OrgDAO.getOrganizador(correo, clave);
            if (!org.getClave_org().equals(clave)) {
                throw new Exception();
            }
            return org;
    }
}

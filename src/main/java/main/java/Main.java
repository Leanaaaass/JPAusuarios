package main.java;

import model.UsuarioAdministrativo;
import model.Departamento;
import service.IDAO;
import service.ImpIDAO;

import java.util.List;

public class Main {

    private static final IDAO dao = new ImpIDAO();

    public static void main(String[] args) {


        Departamento deptocontabilidad = new Departamento("Contabilidad");
        Departamento deptorecursosHumanos = new Departamento("Recursos Humanos");

        dao.insert(deptocontabilidad);
        dao.insert(deptorecursosHumanos);

        UsuarioAdministrativo u = new UsuarioAdministrativo();
        u.setNombre("Leana");
        u.setApellido("Cruz");
        u.setActivo(false);
        u.setDepartamento(deptocontabilidad);

        dao.insert(u);

        List<UsuarioAdministrativo> lista = dao.getAll("UsuarioAdministrativo.findAll", UsuarioAdministrativo.class);
        if (lista != null) {
            lista.forEach(System.out::println);
        } else {
            System.out.println("No se encontraron usuarios.");
        }

    }
}

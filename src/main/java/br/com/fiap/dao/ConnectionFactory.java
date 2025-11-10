package br.com.fiap.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl";
    private static final String USER = "rm561439";
    private static final String PASSWORD = "140403";

    public static Connection obterConexao() {
        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("ERRO: Driver JDBC do Oracle não encontrado no classpath!");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("ERRO ao conectar ao banco de dados!");
            e.printStackTrace();
        }

        return null;
    }
}

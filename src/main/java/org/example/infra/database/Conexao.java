package org.example.infra.database;

import org.example.infra.exceptions.BancoDeDadosException;
import org.example.infra.exceptions.NaoEncontradoException;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexao {

    private static final Properties props = new Properties();

    static {
        try (InputStream input = Conexao.class.getClassLoader().getResourceAsStream("db/db.properties")) {
            if (input == null) {
                throw new NaoEncontradoException("Arquivo db.properties não encontrado!");
            }
            props.load(input);
        } catch (IOException e) {
            throw new BancoDeDadosException("Erro ao carregar configurações do banco", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
        );
    }
}
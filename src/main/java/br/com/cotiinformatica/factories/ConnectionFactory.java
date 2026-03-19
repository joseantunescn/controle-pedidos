package br.com.cotiinformatica.factories;

public class ConnectionFactory {

        public static java.sql.Connection getConnection() throws Exception {
            var host = "localhost";
            var port = "5432";
            var database = "dbpedidos";
            var user = "postgres";
            var password = "coti";
            var url = "jdbc:postgresql://" + host + ":" + port + "/" + database;
            return java.sql.DriverManager.getConnection(url, user, password);

        }

}

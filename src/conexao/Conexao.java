package conexao;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class Conexao {
    public Connection getConexao(){
        try{
            String url = "jdbc:mysql://localhost/AULA01?useSSL=false";
            String usuario = "root";
            String senha = "1234";
            
            System.out.println("Tentando conectar: " + url);
            Connection conn = DriverManager.getConnection(url, usuario, senha);
            System.out.println("✅ Conexão bem-sucedida!");
            return conn;
            
        } catch(SQLException e){
            System.out.println(" Erro de conexão: " + e.getMessage());
            return null;
        }
    }
}
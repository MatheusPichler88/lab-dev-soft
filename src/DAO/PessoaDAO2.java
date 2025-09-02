package DAO;

import beans.Pessoa;
import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PessoaDAO2 {
    private Conexao conexao;
    private Connection conn;

    public PessoaDAO2() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    public Pessoa getPessoa(int id) {
        String sql = "SELECT * FROM pessoa WHERE id = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(
                sql, 
                ResultSet.TYPE_SCROLL_INSENSITIVE, 
                ResultSet.CONCUR_UPDATABLE
            );
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.first()) {
                Pessoa p = new Pessoa();
                p.setId(id);
                p.setNome(rs.getString("nome"));
                p.setSexo(rs.getString("sexo"));
                p.setIdioma(rs.getString("idioma"));
                return p;
            } else {
                return null; // Pessoa não encontrada
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao consultar pessoa: " + ex.getMessage());
            return null;
        }
    }
    
    public void editar(Pessoa pessoa){
        try{
            String sql = "UPDATE pessoa set nome=?, sexo=?, idioma=? WHERE id=?";
                    
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setString(1, pessoa.getNome());
                    stmt.setString(2, pessoa.getSexo());
                    stmt.setString(3, pessoa.getIdioma());
                    stmt.setInt(4, pessoa.getId());
                    stmt.execute();
                    
        }
        catch(SQLException ex){
            System.out.println("Erro ao atualizar pessoa: "+ex.getMessage());
        }
    }
    public void excluir(int id){
        try{
            String sql = "delete from pessoa WHERE id=?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
        }
        catch (SQLException ex){
            System.out.println("Erro ao atualizar");
        }
    }

    }


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    public void cadastrar(Livro livro) {
        String sql;
        sql = "insert into livros (titulo, autores, tradutores, edicao, editora, local_publicacao, " +
                "data_publicacao, numero_paginas, isbn, status) value" + "(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutores());
            stmt.setString(3, livro.getTradutores());
            stmt.setString(4, livro.getEdicao());
            stmt.setString(5, livro.getEditora());
            stmt.setString(6, livro.getLocalPublicacao());
            stmt.setDate(7, livro.getDataPublicacao());
            stmt.setInt(8, livro.getNumeroPaginas());
            stmt.setString(9, livro.getIsbn());
            stmt.setInt(10, livro.getStatus());

            stmt.executeUpdate();
            System.out.println("Livro cadastrado com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editar(Livro livro) {
        String sql = "update livros set titulo = ?, autores = ?, tradutores = ?, edicao = ?, editora = ?," +
                "local_publicacao = ?, data_publicacao = ?, numero_paginas = ?, isbn = ?, status = ? where id = ?";

        try (Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutores());
            stmt.setString(3, livro.getTradutores());
            stmt.setString(4, livro.getEdicao());
            stmt.setString(5, livro.getEditora());
            stmt.setString(6, livro.getLocalPublicacao());
            stmt.setDate(7, livro.getDataPublicacao());
            stmt.setInt(8, livro.getNumeroPaginas());
            stmt.setString(9, livro.getIsbn());
            stmt.setInt(10, livro.getStatus());
            stmt.setInt(11, livro.getId());
            stmt.executeUpdate();

            System.out.println("Livro atualizado com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Livro> listarTodos() {
        List<Livro> livros = new ArrayList<>();
        String sql = "select * from livros order by titulo ASC";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Livro l = new Livro();
                l.setId(rs.getInt("id"));
                l.setTitulo(rs.getString("titulo"));
                l.setAutores(rs.getString("autores"));
                l.setTradutores(rs.getString("tradutores"));
                l.setEdicao(rs.getString("edicao"));
                l.setEditora(rs.getString("editora"));
                l.setLocalPublicacao(rs.getString("local_publicacao"));
                l.setDataPublicacao(rs.getDate("data_publicacao"));
                l.setNumeroPaginas(rs.getInt("numero_paginas"));
                l.setIsbn(rs.getString("isbn"));
                l.setStatus(rs.getInt("status"));
                livros.add(l);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return livros;
    }

    public List<Livro> listarStatus(int status) {
        List<Livro> livros = new ArrayList<>();
        String sql = "select * from livros where status = ? order by titulo ASC";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, status);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Livro l = new Livro();
                    l.setId(rs.getInt("id"));
                    l.setTitulo(rs.getString("titulo"));
                    l.setAutores(rs.getString("autores"));
                    l.setTradutores(rs.getString("tradutores"));
                    l.setEdicao(rs.getString("edicao"));
                    l.setEditora(rs.getString("editora"));
                    l.setLocalPublicacao(rs.getString("local_publicacao"));
                    l.setDataPublicacao(rs.getDate("data_publicacao"));
                    l.setNumeroPaginas(rs.getInt("numero_paginas"));
                    l.setIsbn(rs.getString("isbn"));
                    l.setStatus(rs.getInt("status"));
                    livros.add(l);
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao listar livros por status: " + e.getMessage());
            e.printStackTrace();
        }
        return livros;
    }
}

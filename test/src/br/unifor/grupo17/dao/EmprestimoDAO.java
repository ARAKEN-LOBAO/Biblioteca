package br.unifor.grupo17.dao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.unifor.grupo17.model.Emprestimo;
import br.unifor.grupo17.util.Conexao;

public class EmprestimoDAO {

    public void inserir(Emprestimo emprestimo) throws SQLException {
        String sql = "INSERT INTO Emprestimos (id_aluno, id_livro, data_emprestimo, data_devolucao) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, emprestimo.getIdAluno());
            stmt.setInt(2, emprestimo.getIdLivro());
            stmt.setDate(3, Date.valueOf(emprestimo.getDataEmprestimo()));
            stmt.setDate(4, Date.valueOf(emprestimo.getDataDevolucao()));
            stmt.executeUpdate();
        }
    }

    public List<Emprestimo> listarTodos() throws SQLException {
        List<Emprestimo> lista = new ArrayList<>();
        String sql = "SELECT * FROM Emprestimos";

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Emprestimo e = new Emprestimo();
                e.setIdEmprestimo(rs.getInt("id_emprestimo"));
                e.setIdAluno(rs.getInt("id_aluno"));
                e.setIdLivro(rs.getInt("id_livro"));
                e.setDataEmprestimo(rs.getDate("data_emprestimo").toLocalDate());
                e.setDataDevolucao(rs.getDate("data_devolucao").toLocalDate());
                lista.add(e);
            }
        }

        return lista;
    }

    public Emprestimo buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM Emprestimos WHERE id_emprestimo = ?";
        Emprestimo e = null;

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    e = new Emprestimo();
                    e.setIdEmprestimo(rs.getInt("id_emprestimo"));
                    e.setIdAluno(rs.getInt("id_aluno"));
                    e.setIdLivro(rs.getInt("id_livro"));
                    e.setDataEmprestimo(rs.getDate("data_emprestimo").toLocalDate());
                    e.setDataDevolucao(rs.getDate("data_devolucao").toLocalDate());
                }
            }
        }

        return e;
    }

    public void atualizar(Emprestimo e) throws SQLException {
        String sql = "UPDATE Emprestimos SET id_aluno = ?, id_livro = ?, data_emprestimo = ?, data_devolucao = ? WHERE id_emprestimo = ?";

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, e.getIdAluno());
            stmt.setInt(2, e.getIdLivro());
            stmt.setDate(3, Date.valueOf(e.getDataEmprestimo()));
            stmt.setDate(4, Date.valueOf(e.getDataDevolucao()));
            stmt.setInt(5, e.getIdEmprestimo());
            stmt.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM Emprestimos WHERE id_emprestimo = ?";

        try (Connection conn = Conexao.getConexao(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // Registrar empréstimo
    public static void registrarEmprestimo(int idAluno, int idLivro) throws SQLException {
        try (Connection conexao = Conexao.getConexao()) {
            // Verifica estoque
            String verificaEstoque = "SELECT quantidade_estoque FROM Livros WHERE id_livro = ?";
            try (PreparedStatement stmt = conexao.prepareStatement(verificaEstoque)) {
                stmt.setInt(1, idLivro);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        int estoque = rs.getInt("quantidade_estoque");
                        if (estoque <= 0) {
                            throw new SQLException("Estoque insuficiente para o livro ID: " + idLivro);
                        }
                    } else {
                        throw new SQLException("Livro não encontrado.");
                    }
                }
            }

            // Atualiza estoque
            String atualizaEstoque = "UPDATE Livros SET quantidade_estoque = quantidade_estoque - 1 WHERE id_livro = ?";
            try (PreparedStatement stmt = conexao.prepareStatement(atualizaEstoque)) {
                stmt.setInt(1, idLivro);
                stmt.executeUpdate();
            }

            // Registra empréstimo
            String sql = "INSERT INTO Emprestimos (id_aluno, id_livro, data_devolucao) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setInt(1, idAluno);
                stmt.setInt(2, idLivro);
                stmt.setDate(3, Date.valueOf(LocalDate.now().plusDays(7)));
                stmt.executeUpdate();
            }
        }
    }

    //Devolver livro
    public static void devolverLivro(int idEmprestimo) throws SQLException {
        try (Connection conexao = Conexao.getConexao()) {
            // Recupera o ID do livro
            int idLivro = -1;
            String buscaLivro = "SELECT id_livro FROM Emprestimos WHERE id_emprestimo = ?";
            try (PreparedStatement stmt = conexao.prepareStatement(buscaLivro)) {
                stmt.setInt(1, idEmprestimo);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        idLivro = rs.getInt("id_livro");
                    } else {
                        throw new SQLException("Empréstimo não encontrado.");
                    }
                }
            }

            // Atualiza estoque
            String atualizaEstoque = "UPDATE Livros SET quantidade_estoque = quantidade_estoque + 1 WHERE id_livro = ?";
            try (PreparedStatement stmt = conexao.prepareStatement(atualizaEstoque)) {
                stmt.setInt(1, idLivro);
                stmt.executeUpdate();
            }

            // Deleta o empréstimo
            String excluirEmprestimo = "DELETE FROM Emprestimos WHERE id_emprestimo = ?";
            try (PreparedStatement stmt = conexao.prepareStatement(excluirEmprestimo)) {
                stmt.setInt(1, idEmprestimo);
                stmt.executeUpdate();
            }
        }
    }
    
    public static void buscarPorTituloLivro(String parteTitulo) throws SQLException {
        String sql = "SELECT e.id_emprestimo, a.nome_aluno, l.titulo, e.data_emprestimo, e.data_devolucao " +
                     "FROM Emprestimos e " +
                     "JOIN Alunos a ON e.id_aluno = a.id_aluno " +
                     "JOIN Livros l ON e.id_livro = l.id_livro " +
                     "WHERE l.titulo LIKE ?";
        
        try (Connection conexao = Conexao.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, "%" + parteTitulo + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                System.out.println("ID Empréstimo: " + rs.getInt("id_emprestimo"));
                System.out.println("Aluno: " + rs.getString("nome_aluno"));
                System.out.println("Livro: " + rs.getString("titulo"));
                System.out.println("Data Empréstimo: " + rs.getDate("data_emprestimo"));
                System.out.println("Data Devolução: " + rs.getDate("data_devolucao"));
                System.out.println("-------------------------");
            }
        }
    }
    
    
    public static void buscarPorMatriculaAluno(String matricula) throws SQLException {
        String sql = "SELECT e.id_emprestimo, a.nome_aluno, l.titulo, e.data_emprestimo, e.data_devolucao " +
                     "FROM Emprestimos e " +
                     "JOIN Alunos a ON e.id_aluno = a.id_aluno " +
                     "JOIN Livros l ON e.id_livro = l.id_livro " +
                     "WHERE a.matricula = ?";
        
        try (Connection conexao = Conexao.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, matricula);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                System.out.println("ID Empréstimo: " + rs.getInt("id_emprestimo"));
                System.out.println("Aluno: " + rs.getString("nome_aluno"));
                System.out.println("Livro: " + rs.getString("titulo"));
                System.out.println("Data Empréstimo: " + rs.getDate("data_emprestimo"));
                System.out.println("Data Devolução: " + rs.getDate("data_devolucao"));
                System.out.println("-------------------------");
            }
        }
    }
}
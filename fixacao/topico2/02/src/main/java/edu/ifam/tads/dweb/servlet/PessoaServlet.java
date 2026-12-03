// src/main/java/edu/ifam/tads/dweb/servlet/PessoaServlet.java
package edu.ifam.tads.dweb.servlet;
import edu.ifam.tads.dweb.dao.PessoaDAO;
import edu.ifam.tads.dweb.model.Pessoa;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

public class PessoaServlet extends HttpServlet {
    private PessoaDAO pessoaDAO = new PessoaDAO();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        String acao = req.getParameter("acao");
        if (acao == null) {
            acao = "listar";
        }

        try {
            if (acao.equals("listar")) {
                req.setAttribute("listaPessoas", pessoaDAO.listar());
                req.getRequestDispatcher("pessoas.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException("Erro ao listar pessoas", e);
        }
    }
}
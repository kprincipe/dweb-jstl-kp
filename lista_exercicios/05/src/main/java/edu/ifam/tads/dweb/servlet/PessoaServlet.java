// src/main/java/edu/ifam/tads/dweb/servlet/PessoaServlet.java
package edu.ifam.tads.dweb.servlet;
import edu.ifam.tads.dweb.dao.CidadeDAO;
import edu.ifam.tads.dweb.dao.PessoaDAO;
import edu.ifam.tads.dweb.model.Cidade;
import edu.ifam.tads.dweb.model.Pessoa;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

public class PessoaServlet extends HttpServlet {
    private PessoaDAO pessoaDAO = new PessoaDAO();
    private CidadeDAO cidadeDAO = new CidadeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        String acao = req.getParameter("acao");
        if (acao == null) {
            acao = "listar";
        }

        try {
            if (acao.equals("listar")) {
                String busca = req.getParameter("busca");
                String cidadeFiltro = req.getParameter("cidadeFiltro");
                String msg = req.getParameter("msg");

                if (cidadeFiltro != null) {
                    req.setAttribute("cidadeFiltro", cidadeFiltro);
                }

                if (msg != null) {
                    req.setAttribute("msg", msg);
                }

                req.setAttribute("listaCidades", cidadeDAO.listar());

                if (busca == null || busca.isEmpty()) {
                    req.setAttribute("listaPessoas", pessoaDAO.listar());
                } else {
                    req.setAttribute("listaPessoas", pessoaDAO.buscarNome(busca));
                }
                req.getRequestDispatcher("pessoas.jsp").forward(req, resp);
            } else if (acao.equals("cadastrar")) {
                req.setAttribute("acao", acao);
                req.setAttribute("listaCidades", cidadeDAO.listar());
                req.getRequestDispatcher("cadastro.jsp").forward(req, resp);
            } else if (acao.equals("editar")) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("pessoa", pessoaDAO.buscarPorId(id));
                req.setAttribute("listaCidades", cidadeDAO.listar());
                req.getRequestDispatcher("cadastro.jsp").forward(req, resp);
            } else if (acao.equals("detalhar")) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("pessoaDestaque", pessoaDAO.buscarPorId(id));
                req.getRequestDispatcher("detalhe.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException("Erro ao listar pessoas", e);
        }
    }

    // Adicione o método doPost em PessoaServlet.java
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String acao = req.getParameter("acao");

        if ("salvar".equals(acao)) {
            String idParam = req.getParameter("id");
            String nome = req.getParameter("nome");
            String telefone = req.getParameter("telefone");
            String email = req.getParameter("email");
            String cidadeIdParam = req.getParameter("cidadeId");

            if (nome == null || nome.isEmpty()) {
                req.setAttribute("erro", "O nome é obrigatório!");
                req.getRequestDispatcher("cadastro.jsp").forward(req, resp);
            } else {

                Pessoa pessoa = new Pessoa();
                pessoa.setNome(nome);
                pessoa.setTelefone(telefone);
                pessoa.setEmail(email);

                if (cidadeIdParam != null && !cidadeIdParam.isEmpty()) {
                    Cidade cidade = new Cidade();
                    cidade.setId(Integer.parseInt(cidadeIdParam));
                    pessoa.setCidade(cidade);
                }
                try {
                    if (idParam != null && !idParam.trim().isEmpty()) {
                        pessoa.setId(Integer.parseInt(idParam));
                        pessoaDAO.atualizar(pessoa);
                        resp.sendRedirect("pessoa?acao=listar&msg=salvo");
                    } else {
                        pessoaDAO.inserir(pessoa);
                        resp.sendRedirect("pessoa?acao=listar&msg=cadastrado");
                    }

                } catch (SQLException e) {
                    throw new ServletException("Erro ao salvar pessoa no banco de dados", e);
                }
            }
        } else if (acao.equals("remover")) {
            try {
                String idParam = req.getParameter("id");
                if (idParam != null && !idParam.isEmpty()) {
                    int id = Integer.parseInt(idParam);
                    pessoaDAO.remover(id);
                }
                resp.sendRedirect("pessoa?acao=listar&msg=removido");
            }catch(NumberFormatException e) {
                throw new ServletException("Erro ao remover pessoa com identificador não numérico", e);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
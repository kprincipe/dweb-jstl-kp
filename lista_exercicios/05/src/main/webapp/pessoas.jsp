<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt-br">
    <head>
        <meta charset="UTF-8">
        <title>Gerenciamento de Pessoas - JSTL</title>
    </head>
    <body>
        <c:if test="${ not empty msg }">
        <c:choose>
            <c:when test="${msg == 'salvo'}">
                <p style="color:green;">Pessoa atualizada com sucesso!</p>
            </c:when>
            <c:when test="${msg == 'cadastrado'}">
                <p style="color:green;">Pessoa cadastrada com sucesso!</p>
            </c:when>
            <c:when test="${msg == 'removido'}">
                <p style="color:green;">Pessoa removida com sucesso!</p>
            </c:when>
        </c:choose>
        </c:if>

        <form method="GET" action="pessoa" style="display:inline;">
            <input type="text" name="busca">
            <button type="submit">Buscar</button>

            <select name="cidadeFiltro">
                <option value="" ${empty cidadeFiltro ? 'selected' : ''}>Todas</option>
                <c:forEach var="c" items="${listaCidades}">
                    <option value="${c.id}" ${cidadeFiltro == c.id ? 'selected' : ''}>
                        <c:out value="${c.nome}" /> (<c:out value="${c.estado.sigla}" />)
                    </option>
                </c:forEach>
            </select>
        </form>

        <h2>Gerenciamento de Pessoas com JSTL, Servlet e MySQL</h2>

        <!-- Verifica se a lista está vazia antes de desenhar a tabela -->
        <c:choose>
            <c:when test="${empty listaPessoas}">
            <p>Base vazia</p>
            </c:when>
        <c:otherwise>

        <c:choose>
            <c:when test="${listaPessoas.size() == 0}">
                <p>Base vazia</p>
            </c:when>

            <c:when test="${listaPessoas.size() == 1}">
                <c:out value="${listaPessoas.size()} pessoa cadastrada" />
            </c:when>

            <c:when test="${listaPessoas.size() > 1}">
                <c:out value="${listaPessoas.size()} pessoas cadastradas" />
            </c:when>
        </c:choose>

        <table border="1" cellpadding="5">
        <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>Telefone</th>
        <th>Email</th>
        <th>Cidade</th>
        <th>Estado</th>
        <th>País</th>
        <th>Região</th>
        <th>Ações</th>
        </tr>
        <c:forEach var="p" items="${listaPessoas}" varStatus="status">

        <c:if test="${cidadeFiltro == p.cidade.id  || cidadeFiltro == '' || cidadeFiltro == null}">
        <tr
            <c:if test="${status.index % 2 == 0}">
                style="background-color: #f2f2f2;"
            </c:if>
        >

        <td>${p.id}</td>
        <!-- c:out protege a página contra ataques XSS -->
        <td><c:out value="${p.nome}" /></td>
        <td><c:out value="${p.telefone}" /></td>
        <td><c:out value="${p.email}" /></td>
        <td><c:out value="${not empty p.cidade ? p.cidade.nome : '-'}" /></td>
        <td><c:out value="${not empty p.cidade.estado ? p.cidade.estado.sigla : '-'}" /></td>
        <td><c:out value="${not empty p.cidade.estado.pais ? p.cidade.estado.pais.nome : '-'}" /></td>
        <td>
            <c:choose>
                <c:when test="${p.cidade.nome == 'Manaus' }">
                    <c:out value="Capital" />
                </c:when>

                <c:when test="${not empty p.cidade.nome != 'Manaus' }">
                    <c:out value="Interior" />
                </c:when>

                <c:otherwise>
                    <c:out value="Indefinido" />
                </c:otherwise>
            </c:choose>
        </td>

        <td>
            <!-- Constrói a URL de edição -->
            <c:url var="urlEditar" value="pessoa">
            <c:param name="acao" value="editar" />
            <c:param name="id" value="${p.id}" />
            </c:url>

            <c:url var="urlDetalhar" value="pessoa">
                <c:param name="acao" value="detalhar" />
                <c:param name="id" value="${p.id}" />
            </c:url>

            <a href="${urlDetalhar}">Detalhar</a> |

            <a href="${urlEditar}">Editar</a> |
            <form method="POST" action="pessoa?acao=remover" style="display:inline;">
                <input type="hidden" name="id" value="${p.id}">
                <button type="submit">Remover</button>
            </form>

        </td>
        </tr>
        </c:if>
        </c:forEach>
        </table>
        </c:otherwise>
        </c:choose><br>

        <c:url var="urlCadastrar" value="pessoa">
            <c:param name="acao" value="cadastrar" />
        </c:url>

        <a href="${urlCadastrar}">Cadastrar Nova Pessoa</a>
    </body>
</html>
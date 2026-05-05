<%@page import="model.Empresa"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Empresas</title>
    </head>
    <body>
        <h1>Empresas Cadastradas</h1>
        <table border="1">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nome da Empresa</th>
                </tr>
            </thead>
            <tbody>
                <%
                    // Recupera a lista enviada pelo Servlet ou recuperada via EJB
                    List<Empresa> lista = (List<Empresa>) request.getAttribute("listaEmpresas");
                    if (lista != null) {
                        for (Empresa emp : lista) {
                %>
                <tr>
                    <td><%= emp.getCodigo() %></td>
                    <td><%= emp.getNome() %></td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="2">Nenhuma empresa encontrada.</td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </body>
</html>
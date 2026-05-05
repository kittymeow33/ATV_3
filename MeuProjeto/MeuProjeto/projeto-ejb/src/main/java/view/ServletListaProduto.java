package view;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import ejbs.ProdutoGestorLocal; // Importa a interface que gerencia os produtos

@WebServlet(name = "ServletListaProduto", urlPatterns = {"/ServletListaProduto"})
public class ServletListaProduto extends HttpServlet {

    @EJB
    ProdutoGestorLocal facade;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<html>");
            out.println("<body>");
            out.println("<h1>Lista de Produtos</h1>");
            
            // Percorre a lista de produtos retornada pelo EJB
            facade.obterTodos().forEach(p -> {
                out.println("<p>ID: " + p.getCodigo() + " - Produto: " + p.getNome() + "</p>");
            });
            
            out.println("</body>");
            out.println("</html>");
        }
    }
}
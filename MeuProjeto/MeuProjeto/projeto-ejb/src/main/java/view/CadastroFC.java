package view;

import java.io.IOException;
import java.util.HashMap;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Importação das interfaces de lógica e das estratégias
import ejbs.EmpresaFacadeLocal;
import ejbs.DepartamentoFacadeLocal;

@WebServlet(name = "CadastroFC", urlPatterns = {"/CadastroFC"})
public class CadastroFC extends HttpServlet {

    @EJB
    EmpresaFacadeLocal empresaFacade;
    
    @EJB
    DepartamentoFacadeLocal departamentoFacade;

    // Mapas para gerenciar as estratégias e as ações
    private final HashMap<String, Strategy> estrategia = new HashMap<>();
    private final HashMap<String, String> acoes = new HashMap<>();

    @Override
    public void init() throws ServletException {
        super.init();
        
        // Inicializa as estratégias com seus respectivos EJBs
        estrategia.put("empresa", new EmpresaStrategy(empresaFacade));
        estrategia.put("departamento", new DepartamentoStrategy(departamentoFacade, empresaFacade));

        // Relaciona as ações de Empresa com o gestor "empresa"
        String[] acoesEmpresa = {"listaEmp", "incEmp", "incEmpExec", "excEmpExec"};
        for (String acao : acoesEmpresa) {
            acoes.put(acao, "empresa");
        }

        // Relaciona as ações de Departamento com o gestor "departamento"
        String[] acoesDepto = {"listaDep", "incDep", "incDepExec", "excDepExec"};
        for (String acao : acoesDepto) {
            acoes.put(acao, "departamento");
        }
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String acao = request.getParameter("acao");
        if (acao == null) {
            throw new ServletException("Parâmetro acao requerido");
        }

        // Busca qual estratégia deve processar a ação (empresa ou departamento)
        String gestor = acoes.get(acao);
        Strategy st = estrategia.get(gestor);

        if (st == null) {
            throw new ServletException("Estratégia não encontrada para a ação: " + acao);
        }

        // Executa a lógica e redireciona para a página JSP de destino
        String proximaPagina = st.executar(acao, request);
        request.getRequestDispatcher(proximaPagina).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
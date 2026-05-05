package view;

import javax.servlet.http.HttpServletRequest;
import model.Empresa;
import ejbs.EmpresaFacadeLocal; // Interface que gerencia o banco de empresas

// 1. Definição da Classe Abstrata (Base do Padrão Strategy)
abstract class Strategy<K> {
    protected final K facade;

    public Strategy(K facade) {
        this.facade = facade;
    }

    public abstract String executar(String acao, HttpServletRequest request);
}

// 2. Implementação Específica para Empresa
public class EmpresaStrategy extends Strategy<EmpresaFacadeLocal> {

    public EmpresaStrategy(EmpresaFacadeLocal facade) {
        super(facade);
    }

    @Override
    public String executar(String acao, HttpServletRequest request) {
        String paginaDestino = "ListaEmpresa.jsp";
        
        // Verifica se a ação é nula para evitar erro
        if (acao == null) return paginaDestino;

        switch (acao) {
            case "listaEmp":
                // Busca todas as empresas e coloca na requisição para o JSP ler
                request.setAttribute("lista", facade.findAll());
                break;

            case "excEmpExec":
                // Exclui uma empresa pelo código enviado via parâmetro 'cod'
                Integer codigo = Integer.valueOf(request.getParameter("cod"));
                facade.remove(facade.find(codigo));
                request.setAttribute("lista", facade.findAll());
                break;

            case "incEmpExec":
                // Cria uma nova empresa com a Razão Social vinda do formulário
                String razaoSocial = request.getParameter("razao_social");
                Empresa empresa = new Empresa();
                empresa.setRazaoSocial(razaoSocial);
                facade.create(empresa);
                request.setAttribute("lista", facade.findAll());
                break;

            case "incEmp":
                // Apenas redireciona para a página de formulário
                paginaDestino = "DadosEmpresa.jsp";
                break;
        }
        
        return paginaDestino;
    }
}
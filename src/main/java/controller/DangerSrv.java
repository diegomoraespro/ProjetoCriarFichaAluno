package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;
import model.Treino;
import model.dao.AlunoDaoJpa;
import model.dao.TreinoDaoJpa;

import java.io.IOException;
import java.util.List;

/**
 * Servlet Controller para gerenciar a página de dashboard (danger.jsp).
 * Lida com a listagem de dados (via GET) e a remoção de entidades (via POST).
 */
@WebServlet(name = "DangerSrv", value = "/DangerSrv")
public class DangerSrv extends HttpServlet {

    /**
     * Lida com requisições HTTP GET.
     * Utilizado para ações de leitura de dados que não alteram o estado do servidor.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String acao = request.getParameter("acao");
        if (acao == null) {
            acao = "";
        }

        switch (acao) {
            case "listarTudo":
                try {
                    // 1. Instancia os DAOs necessários.
                    AlunoDaoJpa alunoDao = new AlunoDaoJpa();
                    TreinoDaoJpa treinoDao = new TreinoDaoJpa();

                    // 2. Busca ambas as listas no banco de dados.
                    List<Aluno> listaDeAlunos = alunoDao.listarApenasAlunos();
                    List<Treino> listaDeTreinos = treinoDao.listarTreino();

                    // 3. Adiciona as listas ao objeto request para o JSP poder acessá-las.
                    request.setAttribute("listaAlunos", listaDeAlunos);
                    request.setAttribute("listaTreinos", listaDeTreinos);

                    // 4. Encaminha a requisição para a página JSP para renderizar os dados.
                    RequestDispatcher rd = request.getRequestDispatcher("/danger.jsp");
                    rd.forward(request, response);

                } catch (Exception e) {
                    System.err.println("Erro ao carregar dados para a página: " + e.getMessage());
                    e.printStackTrace();
                    request.setAttribute("erro", "Falha ao carregar dados do banco.");
                    RequestDispatcher rd = request.getRequestDispatcher("/danger.jsp");
                    rd.forward(request, response);
                }
                break;

            default:
                // Se nenhuma ação válida for fornecida via GET, redireciona para a home.
                response.sendRedirect("index.jsp");
                break;
        }
    }

    /**
     * Lida com requisições HTTP POST.
     * Utilizado para ações que modificam dados no servidor, como remoções.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String acao = request.getParameter("acao");
        if (acao == null) {
            acao = "";
        }

        switch (acao) {
            case "removerAluno":
                removerAluno(request);
                // Redireciona de volta para a ação de listagem para recarregar a página com dados atualizados.
                response.sendRedirect("DangerSrv?acao=listarTudo");
                break;

            case "removerTreino":
                removerTreino(request);
                response.sendRedirect("DangerSrv?acao=listarTudo");
                break;

            default:
                // Se uma ação desconhecida for enviada via POST, redireciona para a home.
                response.sendRedirect("index.jsp");
                break;
        }
    }

    /**
     * Orquestra a remoção de um Aluno do banco de dados.
     * @param request A requisição HTTP contendo o 'idAluno'.
     */
    private void removerAluno(HttpServletRequest request) {
        String idAlunoRemoverStr = request.getParameter("idAluno");
        if (idAlunoRemoverStr != null && !idAlunoRemoverStr.trim().isEmpty()) {
            try {
                int idAlunoRemover = Integer.parseInt(idAlunoRemoverStr);
                AlunoDaoJpa alunoDao = new AlunoDaoJpa();
                Aluno alunoParaExcluir = alunoDao.pesquisarPorId(idAlunoRemover);

                if (alunoParaExcluir != null) {
                    alunoDao.excluir(alunoParaExcluir);
                    System.out.println("Aluno '" + alunoParaExcluir.getNome() + "' removido com sucesso.");
                } else {
                    System.out.println("Tentativa de remover aluno com ID " + idAlunoRemover + ", mas não foi encontrado.");
                }
            } catch (Exception e) {
                System.err.println("Erro na operação de remover aluno: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    /**
     * Orquestra a remoção de um Treino do banco de dados.
     * @param request A requisição HTTP contendo o 'idTreino'.
     */
    private void removerTreino(HttpServletRequest request) {
        String idTreinoRemoverStr = request.getParameter("idTreino");
        if (idTreinoRemoverStr != null && !idTreinoRemoverStr.trim().isEmpty()) {
            try {
                int idTreinoRemover = Integer.parseInt(idTreinoRemoverStr);
                TreinoDaoJpa treinoDao = new TreinoDaoJpa();
                Treino treinoParaExcluir = treinoDao.pesquisarPorId(idTreinoRemover);

                if (treinoParaExcluir != null) {
                    treinoDao.excluir(treinoParaExcluir);
                    System.out.println("Treino com ID " + idTreinoRemover + " removido com sucesso.");
                } else {
                    System.out.println("Tentativa de remover treino com ID " + idTreinoRemover + ", mas não foi encontrado.");
                }
            } catch (Exception e) {
                System.err.println("Erro na operação de remover treino: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
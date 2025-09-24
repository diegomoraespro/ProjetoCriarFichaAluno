package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet; // A anotação que resolveu o problema
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.Exercicio;
import model.dao.ExercicioDaoJpa;
import model.dao.InterfaceDao;

@WebServlet(name = "ExercicioSrv", urlPatterns = {"/ExercicioSrv"})
public class ExercicioSrv extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao") != null ? request.getParameter("acao") : "listar";
        InterfaceDao dao = new ExercicioDaoJpa();
        RequestDispatcher rd;

        try {
            switch (acao) {
                case "listar":
                    List<Exercicio> listaExercicios = dao.listar();
                    request.setAttribute("listaExercicios", listaExercicios);

                    String mensagem = request.getParameter("mensagem");
                    if (mensagem != null && mensagem.equals("sucesso")) {
                        request.setAttribute("mensagem", "Ação executada com sucesso!");
                    }

                    rd = request.getRequestDispatcher("instrutor.jsp");
                    rd.forward(request, response);
                    break;

                case "pre-edicao":
                    int idPreEdicao = Integer.parseInt(request.getParameter("idExercicio"));
                    Exercicio exercicioParaEditar = (Exercicio) dao.pesquisarPorId(idPreEdicao);
                    request.setAttribute("exercicio", exercicioParaEditar);
                    System.out.println("--- DEBUG: Buscando exercício com ID: " + idPreEdicao);
                    rd = request.getRequestDispatcher("instrutor.jsp");
                    rd.forward(request, response);
                    break;

                case "pesquisarPorNome":
                    String nomePesquisa = request.getParameter("nomeExercicio");
                    if (nomePesquisa == null || nomePesquisa.trim().isEmpty()) {
                        throw new IllegalArgumentException("O nome do exercício não pode ser vazio.");
                    }

                    // Chama o DAO para buscar exercícios pelo nome
                    List<Exercicio> resultados = dao.pesquisarPorNome(nomePesquisa.trim());

                    // Armazena os resultados no request para o JSP
                    request.setAttribute("listaExercicios", resultados);

                    // Redireciona/encaminha para a página que lista os exercícios
                    rd = request.getRequestDispatcher("instrutor.jsp");
                    rd.forward(request, response);
                    break;
            }
        } catch (Exception e) {
            request.setAttribute("erro", "Erro ao processar a requisição: " + e.getMessage());
            rd = request.getRequestDispatcher("instrutor.jsp");
            rd.forward(request, response);
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher rd;
        try {
            String acao = request.getParameter("acao");
            InterfaceDao dao = new ExercicioDaoJpa();

            if (acao == null) {
                throw new IllegalArgumentException("A ação (parâmetro 'acao') não foi especificada.");
            }
            try {
            switch (acao) {
                case "inclusao":
                    String nomeInclusao = request.getParameter("nomeExercicio");
                    if (nomeInclusao == null || nomeInclusao.trim().isEmpty()) {
                        throw new IllegalArgumentException("O nome do exercício não pode ser vazio.");
                    }
                    Exercicio novoExercicio = new Exercicio(nomeInclusao.trim());
                    dao.incluir(novoExercicio);
                    response.sendRedirect("ExercicioSrv?acao=listar&mensagem=sucesso");
                    break;

                case "edicao":
                    int idEdicao = Integer.parseInt(request.getParameter("idExercicio"));
                    String nomeEdicao = request.getParameter("nomeExercicio");
                    if (nomeEdicao == null || nomeEdicao.trim().isEmpty()) {
                        throw new IllegalArgumentException("O nome do exercício não pode ser vazio.");
                    }
                    Exercicio exercicioEditado = new Exercicio(nomeEdicao.trim());
                    exercicioEditado.setIdExercicio(idEdicao);
                    dao.editar(exercicioEditado);
                    response.sendRedirect("ExercicioSrv?acao=listar&mensagem=sucesso");
                    break;

                case "exclusao":
                    int idExclusao = Integer.parseInt(request.getParameter("idExercicio"));
                    Exercicio exercicioParaExcluir = new Exercicio();
                    exercicioParaExcluir.setIdExercicio(idExclusao);
                    dao.excluir(exercicioParaExcluir);
                    response.sendRedirect("ExercicioSrv?acao=listar&mensagem=sucesso");
                    break;



            }
            } catch (Exception e) {
                e.printStackTrace(); // imprime no console do servidor
                response.getWriter().println("Erro: " + e.getMessage()); // mostra no navegador
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("erro", "Erro ao executar a ação: " + e.getMessage());

            Exercicio exercicioComErro = new Exercicio();
            exercicioComErro.setNome(request.getParameter("nomeExercicio"));
            try {
                String idExercicio = request.getParameter("idExercicio");
                if(idExercicio != null && !idExercicio.isEmpty()){
                    exercicioComErro.setIdExercicio(Integer.parseInt(idExercicio));
                }
            } catch (NumberFormatException nfe) {}
            request.setAttribute("exercicio", exercicioComErro);

            rd = request.getRequestDispatcher("instrutor.jsp");
            rd.forward(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Servlet para gerenciar Exercícios";
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;
import model.Exercicio;
import model.Treino;
import model.dao.AlunoDaoJpa;
import model.dao.ExercicioDaoJpa;
import model.dao.InterfaceDao;

import java.io.IOException;
import java.util.List;


@WebServlet(name = "AlunoSrv", value = "/AlunoSrv")
public class AlunoSrv extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try{
            String acao = request.getParameter("acao");
            RequestDispatcher rd;
            InterfaceDao dao = new AlunoDaoJpa();



            switch (acao){


                case "inclusao":
                    try {
                        // 1. Captura os dados do formulário
                        String idAlunoString = request.getParameter("idAluno");
                        String nomeAluno = request.getParameter("nomeAluno");

                        // 2. Validações básicas (importante para evitar erros)
                        if (idAlunoString == null || idAlunoString.trim().isEmpty() ||
                                nomeAluno == null || nomeAluno.trim().isEmpty()) {
                            throw new IllegalArgumentException("O ID e o Nome do aluno são obrigatórios.");
                        }

                        // 3. Converte o ID para inteiro
                        int idAluno = Integer.parseInt(idAlunoString);

                        // 4. Lógica de negócio com o DAO
                        AlunoDaoJpa daoAluno = new AlunoDaoJpa();

                        // 5. Verifica se o ID do aluno já existe no banco
                        if (daoAluno.pesquisarPorId(idAluno) != null) {
                            throw new IllegalArgumentException("O ID " + idAluno + " já está em uso por outro aluno.");
                        }

                        // 6. Cria e persiste o novo aluno
                        Aluno novoAluno = new Aluno();
                        novoAluno.setIdAluno(idAluno); // Usa o novo método setIdAluno
                        novoAluno.setNome(nomeAluno.trim());
                        daoAluno.incluir(novoAluno);

                        // 7. Redireciona para a página de listagem com mensagem de sucesso
                        response.sendRedirect("ExercicioSrv?acao=listar&mensagem=Aluno+incluido+com+sucesso");

                    } catch (NumberFormatException e) {
                        // Erro específico se o ID digitado não for um número válido
                        String erroMsg = "O ID do aluno deve ser um número válido.";
                        response.sendRedirect("instrutor.jsp?erro=" + java.net.URLEncoder.encode(erroMsg, "UTF-8"));

                    } catch (Exception e) {
                        // Trata outros erros (ID duplicado, nome em branco, etc.)
                        response.sendRedirect("instrutor.jsp?erro=" + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
                    }
                    break;

                case "listar":
                    try {
                        List<Exercicio> lista = dao.listar();
                        request.setAttribute("lista", lista);
                        rd = request.getRequestDispatcher("aluno.jsp");
                        rd.forward(request, response);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "listagem":
                    try {
                        // 1. Crie uma instância de CADA DAO que você precisa.
                        AlunoDaoJpa daoAluno = new AlunoDaoJpa();
                        ExercicioDaoJpa daoExercicio = new ExercicioDaoJpa();

                        // 2. Chame o método de listagem de cada DAO e armazene em variáveis separadas.
                        List<Aluno> listaDeAlunos = daoAluno.listar(); // Ou listar(), mantenha um padrão.
                        List<Exercicio> listaDeExercicios = daoExercicio.listar();

                        // 3. Adicione AMBAS as listas ao request, cada uma com um nome diferente.
                        request.setAttribute("alunos", listaDeAlunos);
                        request.setAttribute("exercicios", listaDeExercicios);

                        // 4. Encaminhe para o JSP.
                        rd = request.getRequestDispatcher("instrutor.jsp");
                        rd.forward(request, response);

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                        e.printStackTrace(); // Use isso para ver o erro completo no console do servidor!
                    }
                    break;

                default:
                    System.out.println("Erro na variavel acao. " + acao);
                    break;

                case "pesquisarPorId":
                    try {
                        // pega o parâmetro "idAluno" da requisição
                        String idStr = request.getParameter("idAluno");
                        if (idStr != null && !idStr.isEmpty()) {
                            int idAluno = Integer.parseInt(idStr);

                            // busca o aluno pelo id
                            AlunoDaoJpa alunoDao = new AlunoDaoJpa();
                            Aluno aluno = alunoDao.pesquisarPorId(idAluno);

                            if (aluno != null) {
                                // pega a lista de treinos do aluno
                                List<Treino> treinos = aluno.getTreinos();

                                // envia a lista para a JSP
                                request.setAttribute("treinos", treinos);
                                request.setAttribute("aluno", aluno);
                                rd = request.getRequestDispatcher("aluno.jsp");
                                rd.forward(request, response);
                            } else {
                                System.out.println("Aluno não encontrado com ID: " + idAluno);
                            }
                        } else {
                            System.out.println("ID do aluno não informado.");
                        }
                    } catch (Exception e) {
                        System.out.println("Erro ao pesquisar treinos do aluno: " + e.getMessage());
                        e.printStackTrace();
                    }
                    break;


            }


        } catch (Exception e){
            System.out.println(e.getMessage());

        }
    }


    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

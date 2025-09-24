package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import model.Aluno;
import model.Exercicio;
import model.Treino;
import model.dao.AlunoDaoJpa;
import model.dao.ExercicioDaoJpa;
import model.dao.TreinoDaoJpa;

@WebServlet(name = "TreinoSrv", value = "/TreinoSrv")
public class TreinoSrv extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String acao = request.getParameter("acao");
        HttpSession session = request.getSession();

        try {
            if (acao == null || acao.trim().isEmpty()) {
                throw new IllegalArgumentException("A ação não foi especificada.");
            }

            switch (acao) {

                case "adicionar": {
                    adicionarExercicio(request, session);
                    response.sendRedirect("ExercicioSrv?acao=listar");
                    break;
                }

                case "remover": {
                    removerExercicio(request, session);
                    response.sendRedirect("ExercicioSrv?acao=listar");
                    break;
                }

                case "inclusao": {
                    incluirTreino(request, session, response);
                    break;
                }

                case "listar": {
                    String idAlunoStr = request.getParameter("matricula"); // ou outro nome do parâmetro
                    if (idAlunoStr == null || idAlunoStr.isEmpty()) {
                        throw new IllegalArgumentException("Matrícula do aluno não informada.");
                    }

                    int idAluno = Integer.parseInt(idAlunoStr);
                    TreinoDaoJpa treinoDao = new TreinoDaoJpa();
                    List<Treino> todosTreinos = treinoDao.listarTodos(); // pega todos os treinos

                    // Cria listas separadas por dia da semana
                    List<Treino> domingo = new ArrayList<>();
                    List<Treino> segunda = new ArrayList<>();
                    List<Treino> terca   = new ArrayList<>();
                    List<Treino> quarta  = new ArrayList<>();
                    List<Treino> quinta  = new ArrayList<>();
                    List<Treino> sexta   = new ArrayList<>();
                    List<Treino> sabado  = new ArrayList<>();

                    for (Treino t : todosTreinos) {
                        if (t.getAluno() != null && t.getAluno().getIdAluno() == idAluno) { // filtra por aluno
                            switch (t.getDiaSemana()) {
                                case SUNDAY:    domingo.add(t); break;
                                case MONDAY:    segunda.add(t); break;
                                case TUESDAY:   terca.add(t); break;
                                case WEDNESDAY: quarta.add(t); break;
                                case THURSDAY:  quinta.add(t); break;
                                case FRIDAY:    sexta.add(t); break;
                                case SATURDAY:  sabado.add(t); break;
                            }
                        }
                    }

                    // Passa as listas filtradas para o JSP
                    request.setAttribute("domingo", domingo);
                    request.setAttribute("segunda", segunda);
                    request.setAttribute("terca", terca);
                    request.setAttribute("quarta", quarta);
                    request.setAttribute("quinta", quinta);
                    request.setAttribute("sexta", sexta);
                    request.setAttribute("sabado", sabado);

                    RequestDispatcher rd = request.getRequestDispatcher("aluno.jsp");
                    rd.forward(request, response);
                    break;
                }



                default:
                    throw new IllegalArgumentException("Ação inválida: " + acao);
            }

        } catch (Exception e) {
            e.printStackTrace();
            String erro = URLEncoder.encode(e.getMessage(), "UTF-8");
            response.sendRedirect("ExercicioSrv?acao=listar&erro=" + erro);
        }
    }

    // ====================== MÉTODOS AUXILIARES ======================

    private void adicionarExercicio(HttpServletRequest request, HttpSession session) throws Exception {
        @SuppressWarnings("unchecked")
        List<Exercicio> listaTreino = (List<Exercicio>) session.getAttribute("listaTreino");
        if (listaTreino == null) listaTreino = new ArrayList<>();

        String idExercicioStr = request.getParameter("idExercicio");
        if (idExercicioStr == null || idExercicioStr.trim().isEmpty())
            throw new IllegalArgumentException("ID do exercício não fornecido.");

        int idExercicio = Integer.parseInt(idExercicioStr);
        Exercicio exercicioParaAdicionar = new ExercicioDaoJpa().pesquisarPorId(idExercicio);

        if (exercicioParaAdicionar != null &&
                listaTreino.stream().noneMatch(e -> e.getIdExercicio() == exercicioParaAdicionar.getIdExercicio())) {
            listaTreino.add(exercicioParaAdicionar);
        }

        session.setAttribute("listaTreino", listaTreino);
    }

    private void removerExercicio(HttpServletRequest request, HttpSession session) {
        String idExercicioRemoverStr = request.getParameter("idItemTreino");

        if (idExercicioRemoverStr != null && !idExercicioRemoverStr.trim().isEmpty()) {
            @SuppressWarnings("unchecked")
            List<Exercicio> listaTreino = (List<Exercicio>) session.getAttribute("listaTreino");
            if (listaTreino != null) {
                int idExercicioRemover = Integer.parseInt(idExercicioRemoverStr);
                listaTreino.removeIf(ex -> ex.getIdExercicio() == idExercicioRemover);
                session.setAttribute("listaTreino", listaTreino);
            }
        }
    }

    private void incluirTreino(HttpServletRequest request, HttpSession session, HttpServletResponse response) throws Exception {
        String diaSemanaStr = request.getParameter("dia_sem");
        String idAlunoStr = request.getParameter("matricula");

        if (diaSemanaStr == null || diaSemanaStr.isEmpty() || idAlunoStr == null || idAlunoStr.isEmpty())
            throw new IllegalArgumentException("Dia da semana ou matrícula não informados.");

        @SuppressWarnings("unchecked")
        List<Exercicio> listaExercicios = (List<Exercicio>) session.getAttribute("listaTreino");
        if (listaExercicios == null || listaExercicios.isEmpty())
            throw new IllegalArgumentException("Não é possível salvar um treino sem exercícios.");

        int idAluno = Integer.parseInt(idAlunoStr);
        Aluno aluno = new AlunoDaoJpa().pesquisarPorId(idAluno);
        if (aluno == null)
            throw new IllegalArgumentException("Aluno não encontrado com matrícula: " + idAluno);



        DayOfWeek diaSemana = converterDiaSemana(diaSemanaStr);

        Treino treino = new Treino(diaSemana, aluno, listaExercicios);
        new TreinoDaoJpa().incluir(treino);

        session.removeAttribute("listaTreino");

        String mensagem = URLEncoder.encode("Treino salvo com sucesso!", "UTF-8");
        response.sendRedirect("ExercicioSrv?acao=listar&mensagem=" + mensagem);
    }

    private DayOfWeek converterDiaSemana(String dia) {
        return switch (dia.toLowerCase()) {
            case "domingo" -> DayOfWeek.SUNDAY;
            case "segunda" -> DayOfWeek.MONDAY;
            case "terca"   -> DayOfWeek.TUESDAY;
            case "quarta"  -> DayOfWeek.WEDNESDAY;
            case "quinta"  -> DayOfWeek.THURSDAY;
            case "sexta"   -> DayOfWeek.FRIDAY;
            case "sabado"  -> DayOfWeek.SATURDAY;
            default -> throw new IllegalArgumentException("Dia da semana inválido: " + dia);
        };
    }

    // ===============================================================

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

    @Override
    public String getServletInfo() {
        return "Servlet para gerenciar a montagem e salvamento de Treinos";
    }
}

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <title>Dashboard do Instrutor</title>
    <link rel="stylesheet" href="css/style2.css">
</head>
<body>

    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="collapse navbar-collapse" id="navbarNav">
        <ul class="navbar-nav">
            <li class="nav-item active">

                <a class="nav-link" href="${pageContext.request.contextPath}/index.jsp">Home</a>
            </li>
            <li class="nav-item active">
                <a class="nav-link" href="${pageContext.request.contextPath}/instrutor.jsp">Instrutor</a>
            </li>
            <li class="nav-item active">
                <a class="nav-link" href="${pageContext.request.contextPath}/aluno.jsp">Aluno</a>
            </li>

        </ul>
    </div>
</nav>

<main class="main-container">

    <div class="botoes-container">
        <form action="DangerSrv" method="GET">
            <button class="btn" type="submit" name="acao" value="listarTudo">Listar Alunos e Treinos</button>


    <div class="tabelas-container">
        <div class="coluna">
            <h3>Alunos</h3>
            <table class="tabela">
                <thead>
                <tr>
                    <th>Matricula</th>
                    <th>Aluno</th>
                    <th>Opções</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="aluno" items="${listaAlunos}">
                    <tr>
                        <td>${aluno.idAluno}</td>
                        <td>${aluno.nome}</td>
                        <td>
                            <form action="DangerSrv" method="POST">
                                <input type="hidden" name="idAluno" value="${aluno.idAluno}" />
                                <button class="btn btn-remover" type="submit" name="acao" value="removerAluno">Remover</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>

        <div class="coluna">
            <h3>Treinos</h3>
            <table class="tabela">
                <thead>
                <tr>
                    <th>Matricula</th>
                    <th>Dia</th>
                    <th>Opções</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="treino" items="${listaTreinos}">
                    <tr>
                        <td>${treino.aluno.idAluno}</td>
                        <td>${treino.diaSemana}</td>
                        <td>
                            <form action="DangerSrv" method="POST">
                                <input type="hidden" name="idTreino" value="${treino.idTreino}" />
                                <button class="btn btn-remover" type="submit" name="acao" value="removerTreino">Remover</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>


            </div>

        </div>

    </form>
    </div>
</main>

</body>
</html>
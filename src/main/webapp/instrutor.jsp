<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Document</title>

  <link rel="stylesheet" href="css/styles.css">
</head>

<body>
<div class="d-flex flex-column justify-content-between">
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

  <main class="alturaPg ml-3">
    <div>
      <form class="form-exercicio">
        <div>
          <a class="btn btn-danger" href="${pageContext.request.contextPath}/danger.jsp">Danger</a>
        </div>
      </form>

      <!-- FORM SALVAR EXERCICIO -->
      <form class="form-exercicio" action="ExercicioSrv" method="post">
        <div id="divflex2" class="input-group">
          <label class="label-form2" for="inpNomeExercicio">Nome do Exercício</label>
          <input type="text" id="inpNomeExercicio" class="form-input" name="nomeExercicio" value="${exercicio.nome}">
        </div>

        <c:if test="${not empty exercicio}">
          <input type="hidden" name="idExercicio" value="${exercicio.idExercicio}">
        </c:if>

        <div class="button-group">
          <c:choose>
            <c:when test="${not empty exercicio}">
              <button class="btn btn-info mt-3" type="submit" name="acao" value="edicao">Salvar Alterações</button>
            </c:when>
            <c:otherwise>
              <button class="btn btn-info mt-3" type="submit" name="acao" value="inclusao">Salvar Novo</button>
            </c:otherwise>
          </c:choose>
        </div>

      </form>

      <!-- FORM FILTRAR EXERCICIO -->
      <form action="ExercicioSrv" method="get" class="Filtro">
        <label class="label-form2" for="inpFiltrar">Pesquisar Exercício</label>
        <input type="text" id="inpFiltrar" name="nomeExercicio" value="${param.nomeExercicio}">
        <input type="hidden" name="acao" value="pesquisarPorNome">
        <button class="btn btn-info mt-3" type="submit" name="acao" value="pesquisarPorNome">Filtrar</button>
      </form>


      <!-- FORM MATRICULAR ALUNO -->
      <form action="AlunoSrv" method="post" class="Filtro">

        <%-- CAMPO PARA A MATRÍCULA (ID) --%>
        <div>
          <label class="label-form" for="inpMatricula">Matrícula</label>
          <%-- O 'name' aqui é "matricula", então o servlet deve ler este parâmetro. --%>
          <%-- O 'value' é útil para repopular o formulário em caso de erro de submissão. --%>
          <input type="text" id="inpMatricula" class="form-control col-md-3" name="idAluno" value="${aluno.idAluno}" placeholder="Digite a matrícula" required>
        </div>

        <%-- NOVO CAMPO ADICIONADO: NOME DO ALUNO --%>
        <div>
          <label class="label-form" for="inpNomeAluno">Nome do Aluno</label>
          <%-- O 'name' aqui é "nomeAluno", que o servlet vai ler. --%>
          <input type="text" id="inpNomeAluno" class="form-control col-md-3" name="nomeAluno" value="${aluno.nome}" placeholder="Digite o nome completo" required>
        </div>

        <%-- BOTÃO DE SUBMISSÃO --%>
        <%-- Este botão envia para o servlet a ação que deve ser executada: "inclusao". --%>
        <button id="btnMatricular" class="btn btn-info mt-3" type="submit" name="acao" value="inclusao">Matricular Aluno</button>
      </form>
    </div>

    <div>
    <form action="ExercicioSrv" method="get" class="Filtro">
      <button class="btn btn-info mt-3" type="submit" name="acao" value="listar">Listar</button>
    </form>
    </div>

    <div class="form-grid">

      <table class="table">
        <thead class="thead-dark">
        <tr>
          <th>Nome Exercicio</th>
          <th>Opções</th>
        </tr>
        </thead>
        <tbody id="bodyTabelaExercicios">
        <c:forEach var="exercicio" items="${listaExercicios}">
          <tr>
            <td>${exercicio.nome}</td>
            <td class="opcoes-cell">

              <form action="TreinoSrv?acao=adicionar" method="POST" style="display: inline-block;">
                <input type="hidden" name="idExercicio" value="${exercicio.idExercicio}" />
                <button type="submit" class="btn btn-sm btn-success" name="acao" value="adicionar">Adicionar</button>
              </form>

              <form action="ExercicioSrv?acao=pre-edicao" method="GET" style="display: inline-block;">
                <input type="hidden" name="idExercicio" value="${exercicio.idExercicio}" />
              <button type="submit" class="btn btn-sm btn-primary" name="acao" value="pre-edicao">Editar</button>
              </form>

              <form action="ExercicioSrv?acao=exclusao" method="POST" style="display: inline-block;">
                <input type="hidden" name="idExercicio" value="${exercicio.idExercicio}" />
                <button type="submit" class="btn btn-sm btn-danger"name="acao" value="exclusao">Excluir</button>
              </form>

            </td>
          </tr>
        </c:forEach>
        </tbody>
      </table>





      <table class="table">
        <thead class="thead-dark">
        <tr>
          <th>Exercicio</th>
          <th>Opções</th>
        </tr>
        </thead>
        <tbody id="bodyTabelaAlternativa">
        <c:forEach var="itemTreino" items="${listaTreino}">
          <tr>
            <td>${itemTreino.nome}</td>
            <td>
              <form action="TreinoSrv?acao=remover" method="POST">

                <input type="hidden" name="idItemTreino" value="${itemTreino.idExercicio}" />
                <button type="submit" name="acao" value="remover">Remover</button>
              </form>
            </td>
          </tr>
        </c:forEach>
        </tbody>
      </table>
    </div>

    <!-- FORM SALVAR TREINO -->
    <form action="TreinoSrv" method="post" class="Filtro2">
      <label class="label-form" for="inpGrupoMuscular">Matricula</label>
      <input type="text" id="inpGrupoMuscular" class="form-control col-md-3" name="matricula" value="${aluno.idAluno}">

      <label class="label-form" for="dia-semana">Dia Semana</label>
      <select name="dia_sem" id="dia-semana" class="combobox-basico">
        <option value="" selected disabled>Selecione...</option>
        <option value="domingo" ${treino.diaSemana == 'domingo' ? 'selected' : ''}>Domingo</option>
        <option value="segunda" ${treino.diaSemana == 'segunda' ? 'selected' : ''}>Segunda-feira</option>
        <option value="terca" ${treino.diaSemana == 'terca' ? 'selected' : ''}>Terça-feira</option>
        <option value="quarta" ${treino.diaSemana == 'quarta' ? 'selected' : ''}>Quarta-feira</option>
        <option value="quinta" ${treino.diaSemana == 'quinta' ? 'selected' : ''}>Quinta-feira</option>
        <option value="sexta" ${treino.diaSemana == 'sexta' ? 'selected' : ''}>Sexta-feira</option>
        <option value="sabado" ${treino.diaSemana == 'sabado' ? 'selected' : ''}>Sábado</option>
      </select>

      <button id="btnSalvarMatricula" class="btn btn-info mt-3" type="submit" name="acao" value="inclusao">Salvar</button>
    </form>

  </main>

</div>
</body>
</html>

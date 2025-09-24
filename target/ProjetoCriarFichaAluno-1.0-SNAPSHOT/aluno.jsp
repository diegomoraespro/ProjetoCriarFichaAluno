<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Plano de Treino - Xtreme Gym</title>

  <link rel="stylesheet" href="css/styles.css">
</head>
<body>

<%-- ================================================================== --%>
<%--                BARRA DE NAVEGAÇÃO SUPERIOR                       --%>
<%-- ================================================================== --%>
<nav class="navbar">
  <div class="collapse navbar-collapse">
    <%-- O ::before no CSS adicionará o nome 'Xtreme Gym' aqui --%>
    <ul class="navbar-nav">
      <li class="nav-item">
        <a class="nav-link" href="${pageContext.request.contextPath}/index.jsp">Home</a>
      </li>
      <li class="nav-item">
        <a class="nav-link" href="${pageContext.request.contextPath}/instrutor.jsp">Instrutor</a>
      </li>
      <li class="nav-item active">
        <a class="nav-link" href="${pageContext.request.contextPath}/aluno.jsp">Aluno</a>
      </li>

    </ul>
  </div>
</nav>

<main>
  <%-- ================================================================== --%>
  <%--      CONTAINER PRINCIPAL PARA AS TABELAS (USA O FLEXBOX)         --%>
  <%-- A classe 'form-grid' fará com que as tabelas fiquem lado a lado --%>
  <%-- ================================================================== --%>
  <div class="form-grid">

    <table class="table">
      <thead class="thead-dark">
      <tr><th>Domingo</th></tr>
      </thead>
      <tbody>
      <c:forEach var="t" items="${domingo}">
        <tr>
          <td>
            <c:forEach var="ex" items="${t.exercicios}">
              ${ex.nome}<br/>
            </c:forEach>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>

    <table class="table">
      <thead class="thead-dark">
      <tr><th>Segunda</th></tr>
      </thead>
      <tbody>
      <c:forEach var="t" items="${segunda}">
        <tr>
          <td>
            <c:forEach var="ex" items="${t.exercicios}">
              ${ex.nome}<br/>
            </c:forEach>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>

    <table class="table">
      <thead class="thead-dark">
      <tr><th>Terça</th></tr>
      </thead>
      <tbody>
      <c:forEach var="t" items="${terca}">
        <tr>
          <td>
            <c:forEach var="ex" items="${t.exercicios}">
              ${ex.nome}<br/>
            </c:forEach>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>

    <table class="table">
      <thead class="thead-dark">
      <tr><th>Quarta</th></tr>
      </thead>
      <tbody>
      <c:forEach var="t" items="${quarta}">
        <tr>
          <td>
            <c:forEach var="ex" items="${t.exercicios}">
              ${ex.nome}<br/>
            </c:forEach>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>

    <table class="table">
      <thead class="thead-dark">
      <tr><th>Quinta</th></tr>
      </thead>
      <tbody>
      <c:forEach var="t" items="${quinta}">
        <tr>
          <td>
            <c:forEach var="ex" items="${t.exercicios}">
              ${ex.nome}<br/>
            </c:forEach>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>

    <table class="table">
      <thead class="thead-dark">
      <tr><th>Sexta</th></tr>
      </thead>
      <tbody>
      <c:forEach var="t" items="${sexta}">
        <tr>
          <td>
            <c:forEach var="ex" items="${t.exercicios}">
              ${ex.nome}<br/>
            </c:forEach>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>

    <table class="table">
      <thead class="thead-dark">
      <tr><th>Sábado</th></tr>
      </thead>
      <tbody>
      <c:forEach var="t" items="${sabado}">
        <tr>
          <td>
            <c:forEach var="ex" items="${t.exercicios}">
              ${ex.nome}<br/>
            </c:forEach>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </div>

  <%-- ================================================================== --%>
  <%--          FORMULÁRIO DE FILTRO PELA MATRÍCULA                     --%>
  <%--         Posicionado abaixo das tabelas, usa a classe 'Filtro'    --%>
  <%-- ================================================================== --%>
  <form action="TreinoSrv?acao=listar" method="get" class="Filtro">

    <label for="inpMatricula" class="label-form">Filtrar por Matrícula:</label>
    <input type="text" id="inpMatricula" class="form-control" name="matricula" placeholder="Digite a matrícula do aluno" value="${param.matricula}">
    <button type="submit" class="btn btn-primary" name="acao" value="listar">Filtrar</button>
  </form>

  <%-- ================================================================== --%>
  <%--       FORMULÁRIO PARA BAIXAR O TREINO PELO DIA DA SEMANA         --%>
  <%--      Posicionado por último, usa a classe 'Filtro2'             --%>
  <%-- ================================================================== --%>
  <form action="DownloadSrv" method="post" class="Filtro2">
    <input type="hidden" name="acao" value="baixarTreinoDia">
    <%-- É importante saber para qual aluno baixar, então passamos a matrícula de novo --%>
    <input type="hidden" name="matricula" value="${param.matricula}">

    <label for="dia-semana" class="label-form">Baixar treino do dia:</label>
    <select name="dia_semana" id="dia-semana" class="combobox-basico">
      <option value="" selected disabled>Selecione um dia...</option>
      <option value="domingo">Domingo</option>
      <option value="segunda">Segunda-feira</option>
      <option value="terca">Terça-feira</option>
      <option value="quarta">Quarta-feira</option>
      <option value="quinta">Quinta-feira</option>
      <option value="sexta">Sexta-feira</option>
      <option value="sabado">Sábado</option>
    </select>
    <button type="submit" class="btn btn-success">Baixar</button>
  </form>

</main>

</body>
</html>
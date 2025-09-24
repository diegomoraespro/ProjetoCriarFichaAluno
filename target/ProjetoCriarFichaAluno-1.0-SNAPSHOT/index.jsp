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
      <div>
        <h3>Xtreme Gym</h3>
      </div>
    </div>
  </main>

</div>
</body>
</html>

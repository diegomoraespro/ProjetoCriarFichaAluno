🏋️‍♂️ Gerenciador de Fichas de Treino para Academias



O Gerenciador de Fichas de Treino tem como objetivo modernizar o processo de criação e gerenciamento de fichas de treino em academias.
Atualmente, muitos instrutores elaboram essas fichas de forma manual, o que torna o processo demorado e suscetível a erros.

Este sistema busca informatizar e simplificar essa tarefa, permitindo que instrutores criem, gerenciem e distribuam as fichas de treino de forma digital, ágil e eficiente.

O foco é atender academias de pequeno porte, oferecendo uma solução simples, prática e funcional.

🚀 Como Executar o Projeto
🔧 Pré-requisitos

Antes de iniciar, certifique-se de ter os seguintes itens instalados:

☕ Java Development Kit (JDK): Versão 17 ou superior

🧱 Apache Maven: Versão 3.x

🐬 MySQL: Banco de dados em execução

🌐 Servidor de Aplicação Web: Compatível com Jakarta EE 10 / Servlet 6.0 (exemplo: Apache Tomcat 10.1+)

💻 IDE recomendada: IntelliJ IDEA, Eclipse ou VS Code com suporte ao Maven

📦 Clonar o Repositório

````
git clone https://github.com/diegomoraespro/ProjetoCriarFichaAluno.git
````
⚙️ Executar o Projeto

Importe o projeto em sua IDE como um projeto Maven.

Configure o banco de dados MySQL, criando o schema conforme definido no arquivo de configuração (persistence.xml).

Atualize as credenciais de conexão com o banco de dados no arquivo de configuração.

Compile e gere o pacote WAR com o Maven:
````
mvn clean package
````

Implante o arquivo .war no seu servidor (ex: Tomcat).

Acesse a aplicação no navegador:
````
http://localhost:8080/ProjetoCriarFichaAluno/index.jsp
````

🛠️ Tecnologias Utilizadas

| Categoria | Tecnologia | Versão |
|------------|-------------|---------|
| ☕ Linguagem | Java | 17 |
| 🔧 Build Tool | Apache Maven | 4.0.0 |
| 🌐 Servidor Web | Tomcat | 10.1+ |
| 🗃️ Persistência | Hibernate ORM | 6.2.7.Final |
| 💾 Banco de Dados | MySQL | 8+ |
| 🔌 Driver BD | MySQL Connector/J | 9.3.0 |
| 🧩 API Web | Jakarta Servlet API | 6.0.0 |
| 🧠 JSTL | Jakarta JSTL | 3.0 |



✨ Funcionalidades Planejadas

👨‍🏫 Para o Instrutor:

✅ Cadastro de Exercícios — Criar e gerenciar novos exercícios no sistema.

🧾 Criação de Fichas de Treino — Montar e personalizar fichas para os alunos.

👥 Gerenciamento de Alunos — Cadastrar e manter a lista de alunos.

🔗 Associação Aluno–Ficha — Atribuir fichas específicas a cada aluno.

🧍 Para o Aluno:

👁️ Visualização de Fichas — Consultar a ficha de treino designada.

🖨️ Download/Impressão — Baixar ou imprimir a ficha do dia.


📜 Licença

Este projeto é de uso livre e aberto para fins educacionais e de aprendizado.
Para uso comercial, entre em contato comigo.

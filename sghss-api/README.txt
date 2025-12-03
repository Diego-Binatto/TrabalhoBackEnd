Para rodar o backend:

Requisitos: JDK 17, Maven, MySQL rodando e acessível.
Configure o banco: ajuste src/main/resources/application.properties (URL, usuário, senha, nome do schema). Certifique-se de que o schema existe.
Seeds: src/main/resources/data.sql insere usuários (admin/admin123, medico/medico123, recepcionista/recep123, paciente/paciente123) e dados mínimos.
Build: na raiz do projeto, rode mvn clean package.
Executar:
Com Maven: mvn spring-boot:run
Ou com o jar: java -jar target/sghss-api-0.0.1-SNAPSHOT.jar
Acesse a API em http://localhost:8080.
Login: POST /api/auth/login com JSON { "username": "admin", "password": "admin123" } para obter o JWT; use Authorization: Bearer <token> nas chamadas.
Documentação: http://localhost:8080/swagger-ui/index.html (se o springdoc estiver habilitado).
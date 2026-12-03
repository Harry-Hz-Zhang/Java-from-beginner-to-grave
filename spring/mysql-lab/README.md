# MySQL lab

Set `MYSQL_ROOT_PASSWORD` and `MYSQL_PASSWORD` in a local `.env` file next to
`compose.yaml` before running `docker compose up -d`. Set `MYSQL_USER` if you
want to use a username other than `spring_lab`.

Set `MYSQL_USER` and `MYSQL_PASSWORD` in the Java run environment for
`spring-08-mybatis`. You can also set `jdbc.username` and `jdbc.password` in
`spring-08-mybatis/src/main/resources/jdbc-local.properties`.

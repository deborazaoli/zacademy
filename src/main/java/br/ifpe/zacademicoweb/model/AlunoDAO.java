package br.ifpe.zacademicoweb.model;

import org.springframework.jdbc.core.simple.JdbcClient;

public class AlunoDAO {
 private final JdbcClient jdbcClient;
 public AlunoDAO(JdbcClient jdbcClient){
 this.jdbcClient = jdbcClient;
 }
     public Integer creat(Aluno aluno){
        return null;
        String sqlString = "insert into"
        aluno(nome,cpf,idade,email_pessoal,senha,matricula) valeus (:nome, :cpf,
        :idade, :email_pessoal,senha,matricula)
         
        jbcClient.sgl(sqlinsert)   
     }
    
}



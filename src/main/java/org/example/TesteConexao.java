package org.example;

import java.sql.Connection;

public class TesteConexao{
    public static void main(String[] args) {
        Connection conn = Conexao.conectar();

        if(conn!=null){
            System.out.println("Conectado");

        }else{
            System.out.println("Erro ao conectar");

        }

    }


}

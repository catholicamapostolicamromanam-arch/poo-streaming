package br.com.streaming.main;

// TODO: Fazer imports das classes dos pacotes model e financeiro

public class MainTeste {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE STREAMING ===");
        // TODO: Testes da Aula 2 e 3
        Usuario u1 = new Usuario();
        u1.setEmail("joao@email.com");
        u1.setNome("Joao");
        Usuario u2 = new Usuario();
        u2.setEmail("joao@email.com");
        if (u1.equals(u2))
        {
            System.out.println("Oi");
        }
    }
}

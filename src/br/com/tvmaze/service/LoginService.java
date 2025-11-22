package br.com.tvmaze.service;


public class LoginService {

    public enum TipoUsuario {
        ADMIN, COMUM
    }

    public static TipoUsuario autenticar(String usuario, String senha) {

        // ADM
        if (usuario.equals("admin") && senha.equals("123"))
            return TipoUsuario.ADMIN;

        // Usuários comuns
        if ((usuario.equals("joao") && senha.equals("123"))
                || (usuario.equals("maria") && senha.equals("555")))
            return TipoUsuario.COMUM;

        return null;
    }
}

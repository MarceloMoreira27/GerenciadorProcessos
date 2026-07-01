/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import entity.Usuario;

/**
 *
 * @author Marcelo e Ritthy
 */
public class UsuarioLogado {

    private static Usuario usuario;
    private static boolean adm;

    public static void logar(Usuario usuarioValidado) {
        usuario = usuarioValidado;
    }

    public static void deslogar() {
        usuario = null;
        adm = false; 
    }

    public static Usuario getUsuario() {
        return usuario;
    }

   
    public static void setAdm(boolean adm) {
        UsuarioLogado.adm = adm;
    }

    public static boolean getAdm() {
        return adm;
    }
}

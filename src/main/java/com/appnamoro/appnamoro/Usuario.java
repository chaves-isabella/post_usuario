package com.appnamoro.appnamoro;

public class Usuario {

    private String nome;
    private String dtNasc;
    private String email;

    public Usuario(){}

    public Usuario(String nome, String dtNasc,String email){
        this.nome = nome;
        this.dtNasc = dtNasc;
        this.email = email;
    }

    public String getNome(){
        return nome;
    }
    public String getDtNasc(){
        return dtNasc;
    }
    public String getEmail(){
        return email;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public void setDtNasc(String dtNasc){
        this.dtNasc = dtNasc;
    }
    public void setEmail(String email){
        this.email = email;
    }


}

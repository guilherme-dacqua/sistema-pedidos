package br.univates.sistemapedidos.negocio;

import br.com.univates.SystemUser;

public class Usuario implements SystemUser{
    
    private String nomeCompleto;
    private String username;
    private int passwordHashcode;
    private String tagList;

    public Usuario(String nomeCompleto, String username, int passwordHashcode, String tagList) {
        this.nomeCompleto = nomeCompleto;
        this.username = username;
        this.passwordHashcode = passwordHashcode;
        this.tagList = tagList;
    }

    public Usuario(String nomeCompleto, String username, String password, String tagList) {
        this(nomeCompleto, username, password.hashCode(), tagList);
    }

    // password em HashCode.
    public int getPasswordHashCode(){
        return passwordHashcode;
    }
    
    // primaryKey do DataBase.
    public String getUsername() {
        return username;
    }

    public String getNomeCompleto(){
        return nomeCompleto;
    }
    
    public void setNomeCompleto(String nomeCompleto){
        this.nomeCompleto = nomeCompleto;
    }

    public String getTagList() {
        return tagList;
    }
    
    public void setTagList(String tagList){
        this.tagList = tagList;
    }
    
    // p/ funcionalidade futura de redefinição de senha.
    // public void setPassword(String password) {
    //     this.passwordHashcode = password.hashCode();
    // }

    @Override
    public String toString() {
        return this.nomeCompleto + " | " + this.username;
    }

}

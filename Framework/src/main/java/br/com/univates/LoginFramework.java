package br.com.univates;

import java.util.ArrayList;

public class LoginFramework {

    private ArrayList<SystemUser> userList;
    
    public void setSystemUser(ArrayList<SystemUser> userList){
        this.userList = userList;
    }
    
    public void showLoginDialog(String tag) throws UnauthorizedException{
        TelaLogin_ tela = new TelaLogin_(this, tag);
        tela.setVisible(true);
        
        
        if(!tela.isLoginValido()){
            throw new UnauthorizedException();
        }
    }
    
    public boolean validarLogin(String username, String password, String tag){
        boolean login = false;
        for(SystemUser user : userList){
            if(user.getUsername().equals(username)){
                // encontrou o usuário na lista.
                if(user.getPasswordHashCode() == password.hashCode()){
                    if(user.getTagList().equals(tag)){
                        login = true;
                    } else{ /* usuário não está no grupo de acesso. */}
                } else{ /* senhas não coincidem. */}
            }
        }
        
        return login;
    }
    
}

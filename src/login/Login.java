
package login;

import javax.swing.JOptionPane;


public class Login {

    
    public static void main(String[] args) {
        
        String login = "";
        String senha = "";
        
        while(login != "admin" && senha != "1313"){
        JOptionPane.showMessageDialog(null, "Digite seu login e senha");
        login = JOptionPane.showInputDialog("Login: ");     
        senha = JOptionPane.showInputDialog("Senha: ");
        if(login != "admin" && senha != "1313"){
            JOptionPane.showMessageDialog(null, "Login realizado com sucesso");
            
        }
        }
        
        
            
         
        
        

    }

}

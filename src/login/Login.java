package login;

import javax.swing.JOptionPane;

public class Login {

    public static void main(String[] args) {

        String login = "";
        String senha = "";
        int tentativas = 3;
        int resposta = 0;

        while (tentativas > 0) {
            JOptionPane.showMessageDialog(null, "Digite seu login e senha");
            login = JOptionPane.showInputDialog("Login: ");
            senha = JOptionPane.showInputDialog("Senha: ");
            if (login.equals("admin") && senha.equals("1313")) {
                JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");
                break;
            } else {
                tentativas--;
                resposta = JOptionPane.showConfirmDialog(null, "Login ou senha inválidos. Tentativas " + tentativas);

            }
        }

        if (tentativas == 0) {
            JOptionPane.showMessageDialog(null, "Número de tentativas excedido. Tente novamente mais tarde! °-°b");
            if (resposta == JOptionPane.CLOSED_OPTION) {
                JOptionPane.showMessageDialog(null, "Sistema finalizado.");
            } else {
                JOptionPane.showMessageDialog(null, "Sistema finalizado.");
            }
        }

    }

}

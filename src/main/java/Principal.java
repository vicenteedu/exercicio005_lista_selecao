
import javax.swing.JOptionPane;


public class Principal {

    public static void main(String[] args) {
        int n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro número: " ));
        int n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo número: " ));
        int n3 = Integer.parseInt(JOptionPane.showInputDialog("Digite o terceiro número: " ));
        
        if (n1 <= n2 && n1 <=n3){
            JOptionPane.showMessageDialog(null,"O menor é: " + n1);
            
        }else if (n2 <=n1 && n2 <=n3){
            JOptionPane.showMessageDialog(null,"O menor é: " + n2);
        }else{
            JOptionPane.showMessageDialog(null,"O menor é: " + n3);
        }
    }
}

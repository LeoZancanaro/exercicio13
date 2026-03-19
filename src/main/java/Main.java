
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        double salario = Double.parseDouble(JOptionPane.showInputDialog("Qual o seu salário"));
        double emprestimo = Double.parseDouble(JOptionPane.showInputDialog("Quanto quer de emprestimo"));

        if (emprestimo <= salario * 0.30) {
            JOptionPane.showMessageDialog(null, "O emprestimo pode ser concebido");
        } else {
            JOptionPane.showMessageDialog(null, "O emprestimo não pode ser concebido");
        }
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MarkupGUI {
    public static void main(String[] args) {
        // Cria a janela
        JFrame frame = new JFrame("Calculadora de Markup");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new GridLayout(5, 2, 5, 5));

        // Componentes
        JLabel labelCusto = new JLabel("Digite o custo do produto:");
        JTextField inputCusto = new JTextField();

        JButton calcularBtn = new JButton("Calcular");

        JLabel labelMarkup = new JLabel("Valor do Markup (0,7):");
        JLabel resultadoMarkup = new JLabel("-");

        JLabel labelPreco = new JLabel("Preço de Venda:");
        JLabel resultadoPreco = new JLabel("-");

        // Adiciona componentes na tela
        frame.add(labelCusto);
        frame.add(inputCusto);
        frame.add(calcularBtn);
        frame.add(new JLabel()); // espaço vazio
        frame.add(labelMarkup);
        frame.add(resultadoMarkup);
        frame.add(labelPreco);
        frame.add(resultadoPreco);

        // Ação do botão
        calcularBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double custo = Double.parseDouble(inputCusto.getText());
                    double markup = 0.7;
                    double valorMarkup = custo * markup;
                    double precoVenda = custo + valorMarkup;

                    resultadoMarkup.setText(String.format("%.2f", valorMarkup));
                    resultadoPreco.setText(String.format("%.2f", precoVenda));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Digite um valor numérico válido!");
                }
            }
        });

        // Exibe a janela
        frame.setVisible(true);
    }
}

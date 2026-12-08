package br.com.academia;

import br.com.academia.view.TelaCadastroAluno;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Mantém o visual padrão do Swing caso o tema do sistema não esteja disponível.
            }

            new TelaCadastroAluno().setVisible(true);
        });
    }
}

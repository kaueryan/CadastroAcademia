package br.com.academia.view;

import br.com.academia.database.Conexao;
import br.com.academia.model.Aluno;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TelaCadastroAluno extends JFrame {
    private final JTextField campoNome = new JTextField(22);
    private final JTextField campoIdade = new JTextField(22);
    private final JTextField campoPeso = new JTextField(22);
    private final JTextField campoAltura = new JTextField(22);
    private final JTextField campoObjetivo = new JTextField(22);

    public TelaCadastroAluno() {
        setTitle("Academia | Cadastro de Alunos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 510);
        setMinimumSize(new Dimension(500, 470));
        setLocationRelativeTo(null);
        setContentPane(criarConteudo());
    }

    private JPanel criarConteudo() {
        JPanel principal = new JPanel(new BorderLayout(0, 18));
        principal.setBorder(new EmptyBorder(22, 28, 24, 28));
        principal.setBackground(new Color(245, 247, 250));

        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        cabecalho.setBackground(new Color(24, 59, 96));
        cabecalho.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel titulo = new JLabel("ACADEMIA");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("Sistema de Cadastro de Alunos");
        subtitulo.setForeground(new Color(220, 232, 245));
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        cabecalho.add(titulo);
        cabecalho.add(Box.createVerticalStrut(5));
        cabecalho.add(subtitulo);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 236)),
                new EmptyBorder(18, 20, 18, 20)
        ));

        adicionarCampo(formulario, "Nome:", campoNome, 0);
        adicionarCampo(formulario, "Idade:", campoIdade, 1);
        adicionarCampo(formulario, "Peso (kg):", campoPeso, 2);
        adicionarCampo(formulario, "Altura (m):", campoAltura, 3);
        adicionarCampo(formulario, "Objetivo:", campoObjetivo, 4);

        JPanel botoes = new JPanel(new GridLayout(2, 2, 10, 10));
        botoes.setOpaque(false);

        JButton botaoIncluir = criarBotao("Incluir", new Color(36, 99, 160));
        JButton botaoLimpar = criarBotao("Limpar", new Color(100, 116, 139));
        JButton botaoApresentar = criarBotao("Apresenta Dados", new Color(22, 132, 91));
        JButton botaoSair = criarBotao("Sair", new Color(184, 66, 66));

        botaoIncluir.addActionListener(e -> incluirAluno());
        botaoLimpar.addActionListener(e -> limparCampos());
        botaoApresentar.addActionListener(e -> apresentarDados());
        botaoSair.addActionListener(e -> sair());

        botoes.add(botaoIncluir);
        botoes.add(botaoLimpar);
        botoes.add(botaoApresentar);
        botoes.add(botaoSair);

        JPanel centro = new JPanel(new BorderLayout(0, 14));
        centro.setOpaque(false);
        centro.add(formulario, BorderLayout.CENTER);
        centro.add(botoes, BorderLayout.SOUTH);

        principal.add(cabecalho, BorderLayout.NORTH);
        principal.add(centro, BorderLayout.CENTER);
        return principal;
    }

    private void adicionarCampo(JPanel painel, String texto, JTextField campo, int linha) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 4, 7, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        painel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        campo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(250, 32));
        painel.add(campo, gbc);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto);

        botao.setFont(new Font("SansSerif", Font.BOLD, 14));
        botao.setForeground(Color.WHITE);
        botao.setBackground(cor);

        botao.setOpaque(true);
        botao.setContentAreaFilled(true);
        botao.setBorderPainted(false);
        botao.setFocusPainted(false);
        botao.setRolloverEnabled(false);

        botao.setBorder(new EmptyBorder(12, 10, 12, 10));
        botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return botao;
    }

    private Aluno lerAlunoDaTela() {
        String nome = campoNome.getText().trim();
        int idade = Integer.parseInt(campoIdade.getText().trim());
        float peso = Float.parseFloat(campoPeso.getText().trim().replace(",", "."));
        float altura = Float.parseFloat(campoAltura.getText().trim().replace(",", "."));
        String objetivo = campoObjetivo.getText().trim();

        return new Aluno(nome, idade, peso, altura, objetivo);
    }

    private void incluirAluno() {
        try {
            Aluno aluno = lerAlunoDaTela();

            String sql = "INSERT INTO aluno (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement comando = conexao.prepareStatement(sql)) {

                comando.setString(1, aluno.getNome());
                comando.setInt(2, aluno.getIdade());
                comando.setFloat(3, aluno.getPeso());
                comando.setFloat(4, aluno.getAltura());
                comando.setString(5, aluno.getObjetivo());

                comando.executeUpdate();
                JOptionPane.showMessageDialog(this,
                        "Aluno cadastrado com sucesso!",
                        "Cadastro realizado",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(this,
                    "Confira os campos numéricos: idade deve ser inteira; peso e altura devem ser números.",
                    "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE);
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(this,
                    "Não foi possível cadastrar o aluno. Verifique a conexão e os dados do MySQL.\n\nDetalhes: "
                            + erro.getMessage(),
                    "Erro no banco de dados",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void apresentarDados() {
        try {
            Aluno aluno = lerAlunoDaTela();
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            String json = gson.toJson(aluno);

            JTextArea areaJson = new JTextArea(json, 10, 30);
            areaJson.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
            areaJson.setEditable(false);
            areaJson.setCaretPosition(0);

            JOptionPane.showMessageDialog(this,
                    new JScrollPane(areaJson),
                    "Dados do aluno em JSON",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(this,
                    "Preencha idade, peso e altura com valores numéricos válidos.",
                    "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limparCampos() {
        campoNome.setText("");
        campoIdade.setText("");
        campoPeso.setText("");
        campoAltura.setText("");
        campoObjetivo.setText("");
        campoNome.requestFocus();
    }

    private void sair() {
        int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja realmente sair?",
                "Confirmar saída",
                JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {
            dispose();
        }
    }
}

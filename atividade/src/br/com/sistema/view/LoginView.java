package br.com.sistema.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {

    private JTextField txtLogin = new JTextField(15);
    private JPasswordField txtSenha = new JPasswordField(15);
    private JButton btnEntrar = new JButton("Entrar");
    private JButton btnCadastrar = new JButton("Novo Usuário");
    private JLabel lblStatus = new JLabel(" ", SwingConstants.CENTER);
    private DefaultTableModel modeloTabela;

    public LoginView() {
        setTitle("Acesso e Cadastro do Sistema");
        setSize(450, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel painelTopo = new JPanel(new BorderLayout(5, 5));

        JPanel painelCampos = new JPanel(new GridLayout(2, 2, 8, 8));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(15, 20, 5, 20));
        painelCampos.add(new JLabel("Login:"));
        painelCampos.add(txtLogin);
        painelCampos.add(new JLabel("Senha:"));
        painelCampos.add(txtSenha);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        painelBotoes.add(btnEntrar);
        painelBotoes.add(btnCadastrar);

        painelTopo.add(painelCampos, BorderLayout.NORTH);
        painelTopo.add(painelBotoes, BorderLayout.CENTER);

        modeloTabela = new DefaultTableModel();
        modeloTabela.addColumn("Nº");
        modeloTabela.addColumn("Usuário Cadastrado");
        JTable tabela = new JTable(modeloTabela);
        JScrollPane scrollTabela = new JScrollPane(tabela);

        lblStatus.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        add(painelTopo, BorderLayout.NORTH);
        add(scrollTabela, BorderLayout.CENTER);
        add(lblStatus, BorderLayout.SOUTH);
    }

    public String getLogin() { return txtLogin.getText(); }
    public String getSenha() { return new String(txtSenha.getPassword()); }
    public void limparCampos() { txtLogin.setText(""); txtSenha.setText(""); txtLogin.requestFocus(); }

    public void atualizarTabela(java.util.List<String> usuarios) {
        modeloTabela.setRowCount(0);
        int i = 1;
        for (String u : usuarios) {
            modeloTabela.addRow(new Object[]{i++, u});
        }
    }

    public void exibirMensagem(String msg, Color cor) {
        lblStatus.setForeground(cor);
        lblStatus.setText(msg);
    }

    public void addEntrarListener(ActionListener l) { btnEntrar.addActionListener(l); }
    public void addCadastrarListener(ActionListener l) { btnCadastrar.addActionListener(l); }
}

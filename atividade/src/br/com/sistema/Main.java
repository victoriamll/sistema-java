package br.com.sistema;

import br.com.sistema.controller.CadastroController;
import br.com.sistema.model.UsuarioModel;
import br.com.sistema.view.CadastroView;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UsuarioModel model = new UsuarioModel();
            CadastroView view = new CadastroView();
            int i = 1;
            for (String nome : model.getUsuarios()) view.adicionarLinhaTabela(i, nome);
            new CadastroController(model, view);
            view.setVisible(true);
});
}
}
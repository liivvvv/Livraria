import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;

public class LivrariaForm extends JFrame {
    private JButton cadastrarButton;
    private JButton editarButton;
    private JButton listarButton;
    private JButton listarPorStatusButton;
    private JButton salvarButton;
    private JTextField TF_Titulo;
    private JTextField TF_Autor;
    private JTextField TF_Tradutor;
    private JTextField TF_Edicao;
    private JTextField TF_Editora;
    private JTextField TF_Local;
    private JTextField TF_Data;
    private JTextField TF_Paginas;
    private JTextField TF_ISBN;
    private JTextField TF_Status;
    private JTextField TF_id;
    private JLabel Lb_Livraria;
    private JLabel Lb_Titulo;
    private JLabel Lb_Autor;
    private JLabel Lb_Tradutor;
    private JLabel Lb_Edicao;
    private JLabel Lb_Editora;
    private JLabel Lb_Local;
    private JLabel Lb_Data;
    private JLabel Lb_Paginas;
    private JLabel Lb_ISBN;
    private JLabel Lb_Status;
    private JLabel Lb_id;
    private JTable tabelaListaLivros;
    private JPanel Livraria;
    private JComboBox<String> Cb_Status;

    LivroDAO dao = new LivroDAO();

    DefaultTableModel modeloTabela = new DefaultTableModel(
            new Object[]{"ID", "Título", "Autor(es)", "Tradutor(es)", "Edição", "Editora", "Local Publicação", "Data Publicação", "N° Páginas", "ISBN", "Status"}, 0
    );

    public LivrariaForm() {
        setContentPane(Livraria);
        tabelaListaLivros.setModel(modeloTabela);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Livraria Lively");
        setSize(1100, 800);
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(true);

        limparCampos();
        habilitarCampos(true);
        salvarButton.setEnabled(false);

        cadastrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String titulo = TF_Titulo.getText().trim();
                    String autores = TF_Autor.getText().trim();
                    String tradutores = TF_Tradutor.getText().trim();
                    String edicao = TF_Edicao.getText().trim();
                    String editora = TF_Editora.getText().trim();
                    String localPublicacao = TF_Local.getText().trim();
                    String dataPublicacaoString = TF_Data.getText();
                    java.sql.Date dataPublicacao = java.sql.Date.valueOf(dataPublicacaoString);
                    int numeroPaginas = Integer.parseInt(TF_Paginas.getText());
                    String isbn = TF_ISBN.getText().trim();
                    int status = 3; // padrão

                    dao.cadastrar(new Livro(titulo, autores, tradutores, edicao, editora, localPublicacao, dataPublicacao, numeroPaginas, isbn, status));
                    JOptionPane.showMessageDialog(null, "Livro cadastrado com sucesso!");
                    limparCampos();
                    listarButton.doClick(); // atualiza a tabela
                } catch (Exception erro) {
                    erro.printStackTrace();
                }
            }
        });
        editarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int linhaSelecionada = tabelaListaLivros.getSelectedRow();
                if (linhaSelecionada != -1) {
                    String id = modeloTabela.getValueAt(linhaSelecionada, 0).toString();
                    TF_id.setText(id);
                    TF_Titulo.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 1).toString());
                    TF_Autor.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 2).toString());
                    TF_Tradutor.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 3).toString());
                    TF_Edicao.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 4).toString());
                    TF_Editora.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 5).toString());
                    TF_Local.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 6).toString());
                    TF_Data.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 7).toString());
                    TF_Paginas.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 8).toString());
                    TF_ISBN.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 9).toString());
                    TF_Status.setText(tabelaListaLivros.getValueAt(linhaSelecionada, 10).toString());

                    habilitarCampos(true);
                    cadastrarButton.setEnabled(false);
                    salvarButton.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Selecione uma linha para editar.");
                }
            }
        });
        salvarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String titulo = TF_Titulo.getText().trim();
                    String autores = TF_Autor.getText().trim();
                    String tradutores = TF_Tradutor.getText().trim();
                    String edicao = TF_Edicao.getText().trim();
                    String editora = TF_Editora.getText().trim();
                    String localPublicacao = TF_Local.getText().trim();
                    String dataPublicacaoString = TF_Data.getText();
                    java.sql.Date dataPublicacao = java.sql.Date.valueOf(dataPublicacaoString);
                    int numeroPaginas = Integer.parseInt(TF_Paginas.getText());
                    String isbn = TF_ISBN.getText().trim();
                    int status = Integer.parseInt(TF_Status.getText());

                    int id = Integer.parseInt(TF_id.getText());
                    Livro livroAtualizado = new Livro(titulo, autores, tradutores, edicao, editora, localPublicacao, dataPublicacao, numeroPaginas, isbn, status);
                    livroAtualizado.setId(id);
                    dao.editar(livroAtualizado);
                    JOptionPane.showMessageDialog(null, "Livro atualizado com sucesso!");
                    limparCampos();
                    cadastrarButton.setEnabled(true);
                    listarButton.doClick();
                } catch (Exception erro) {
                    JOptionPane.showMessageDialog(null, "Erro ao salvar: " + erro.getMessage());
                }
            }
        });
        listarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modeloTabela.setRowCount(0);
                for (Livro l : dao.listarTodos()) {
                    modeloTabela.addRow(new Object[]{
                            l.getId(),
                            l.getTitulo(),
                            l.getAutores(),
                            l.getTradutores(),
                            l.getEdicao(),
                            l.getEditora(),
                            l.getLocalPublicacao(),
                            l.getDataPublicacao(),
                            l.getNumeroPaginas(),
                            l.getIsbn(),
                            traduzirStatus(l.getStatus())
                    });
                }
            }
        });
        Cb_Status.addItem("Selecione um status");
        Cb_Status.addItem("Ativo");
        Cb_Status.addItem("Manutenção");
        Cb_Status.addItem("Baixa");
        listarPorStatusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String status = Cb_Status.getSelectedItem().toString();
                if (status.equals("Selecione um status")) {
                    JOptionPane.showMessageDialog(null, "Escolha um status para filtrar");
                    return;
                }
                int statusNumero;
                switch (status) {
                    case "Ativo":
                        statusNumero = 3;
                        break;
                    case "Manutenção":
                        statusNumero = 2;
                        break;
                    case "Baixa":
                        statusNumero = 1;
                        break;
                    default:
                        return;
                }
                modeloTabela.setRowCount(0);
                for (Livro l : dao.listarStatus(statusNumero)) {
                    modeloTabela.addRow(new Object[]{
                            l.getId(),
                            l.getTitulo(),
                            l.getAutores(),
                            l.getTradutores(),
                            l.getEdicao(),
                            l.getEditora(),
                            l.getLocalPublicacao(),
                            l.getDataPublicacao(),
                            l.getNumeroPaginas(),
                            l.getIsbn(),
                            traduzirStatus(l.getStatus())
                    });
                }
            }
        });
    }

    private void limparCampos() {
        TF_id.setText("");
        TF_Titulo.setText("");
        TF_Autor.setText("");
        TF_Tradutor.setText("");
        TF_Edicao.setText("");
        TF_Editora.setText("");
        TF_Local.setText("");
        TF_Data.setText("");
        TF_Paginas.setText("");
        TF_ISBN.setText("");
        TF_Status.setText("");
        cadastrarButton.setEnabled(true);
        salvarButton.setEnabled(false);
    }

    private void habilitarCampos(boolean status) {
        TF_Titulo.setEnabled(status);
        TF_Autor.setEnabled(status);
        TF_Tradutor.setEnabled(status);
        TF_Edicao.setEnabled(status);
        TF_Editora.setEnabled(status);
        TF_Local.setEnabled(status);
        TF_Data.setEnabled(status);
        TF_Paginas.setEnabled(status);
        TF_ISBN.setEnabled(status);
        TF_Status.setEnabled(status);
    }

    private String traduzirStatus(int status) {
        switch (status) {
            case 1:
                return "Baixa";
            case 2:
                return "Manutenção";
            case 3:
                return "Ativo";
            default:
                return "Desconhecido";
        }
    }
}
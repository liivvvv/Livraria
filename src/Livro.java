import java.sql.Date;

public class Livro {
    private int id;
    private String titulo;
    private String autores;
    private String tradutores;
    private String edicao;
    private String editora;
    private String localPublicacao;
    private Date dataPublicacao;
    private int numeroPaginas;
    private String isbn;
    private int status;

    public Livro() {}

    public Livro(String titulo, String autores, String tradutores, String edicao, String editora, String localPublicacao, Date dataPublicacao, int numeroPaginas, String isbn, int status) {
        this.setTitulo(titulo);
        this.setAutores(autores);
        this.setTradutores(tradutores);
        this.setEdicao(edicao);
        this.setEditora(editora);
        this.setLocalPublicacao(localPublicacao);
        this.setDataPublicacao(dataPublicacao);
        this.setNumeroPaginas(numeroPaginas);
        this.setIsbn(isbn);
        this.setStatus(status);
    }

    public Livro(int id, String titulo, String autores, String tradutores, String edicao, String editora, String localPublicacao, Date dataPublicacao, int numeroPaginas, String isbn, int status) {
        this.setId(id);
        this.setTitulo(titulo);
        this.setAutores(autores);
        this.setTradutores(tradutores);
        this.setEdicao(edicao);
        this.setEditora(editora);
        this.setLocalPublicacao(localPublicacao);
        this.setDataPublicacao(dataPublicacao);
        this.setNumeroPaginas(numeroPaginas);
        this.setIsbn(isbn);
        this.setStatus(status);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutores() {
        return autores;
    }

    public void setAutores(String autores) {
        this.autores = autores;
    }

    public String getTradutores() {
        return tradutores;
    }

    public void setTradutores(String tradutores) {
        this.tradutores = tradutores;
    }

    public String getEdicao() {
        return edicao;
    }

    public void setEdicao(String edicao) {
        this.edicao = edicao;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getLocalPublicacao() {
        return localPublicacao;
    }

    public void setLocalPublicacao(String localPublicacao) {
        this.localPublicacao = localPublicacao;
    }

    public Date getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(Date dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}

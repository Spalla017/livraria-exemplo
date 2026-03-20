package controle;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import modelo.Autor;
import modelo.Livro;
import service.AutorService;
import service.LivroService;

@ViewScoped
@ManagedBean
public class LivroBean {
	@EJB
	private LivroService livroService;	
	@EJB
	private AutorService autorService;
	
	private Livro livro = new Livro();
	private Livro livroAux = new Livro();
	
	private List<Livro> livros = new ArrayList<Livro>();
	private List<Autor> autores = new ArrayList<Autor>();
	private Long idAutor=0L;
	
	public void exibirAutoresDoLivro(Livro l) {
		//retorna o Livro com os autores e armazena em livroAux
		livroAux = livroService.retornarLivroComAutores(l);
	} 
	
	private void atualizarLista() {
		livros = livroService.listAll();		
	}
	
	@PostConstruct
	public void iniciar() {
		atualizarLista();
		autores = autorService.listAll();		
	}
	
	public void gravar() {
		livroService.create(livro);
		livro = new Livro();
		atualizarLista();
		FacesContext.getCurrentInstance().
			addMessage("msg", new FacesMessage
				("Ação realizada", "Livro Gravado!"));
	}

	public LivroService getLivroService() {
		return livroService;
	}

	public void setLivroService(LivroService livroService) {
		this.livroService = livroService;
	}

	public AutorService getAutorService() {
		return autorService;
	}

	public void setAutorService(AutorService autorService) {
		this.autorService = autorService;
	}

	public Livro getLivro() {
		return livro;
	}

	public void setLivro(Livro livro) {
		this.livro = livro;
	}

	public List<Livro> getLivros() {
		return livros;
	}

	public void setLivros(List<Livro> livros) {
		this.livros = livros;
	}

	public List<Autor> getAutores() {
		return autores;
	}

	public void setAutores(List<Autor> autores) {
		this.autores = autores;
	}

	public Long getIdAutor() {
		return idAutor;
	}

	public void setIdAutor(Long idAutor) {
		this.idAutor = idAutor;
	}

	public Livro getLivroAux() {
		return livroAux;
	}

	public void setLivroAux(Livro livroAux) {
		this.livroAux = livroAux;
	}

}

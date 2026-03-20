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
import service.AutorService;

@ViewScoped
@ManagedBean
public class AutorBean {	
	@EJB
	private AutorService autorService;	
	private Autor autor = new Autor();
	private List<Autor> autores = new ArrayList<Autor>();
	
	@PostConstruct
	public void init() {
		atualizarLista();
	}
	
	private void atualizarLista() {
		autores = autorService.listAll();
	}
	
	public void gravar() {
		autorService.create(autor);
		autor = new Autor();
		atualizarLista();
		FacesContext.getCurrentInstance().
			addMessage("msg", new FacesMessage
				("Ação realizada", "Autor Gravado!"));
	}

	public AutorService getAutorService() {
		return autorService;
	}

	public void setAutorService(AutorService autorService) {
		this.autorService = autorService;
	}

	public Autor getAutor() {
		return autor;
	}

	public void setAutor(Autor autor) {
		this.autor = autor;
	}

	public List<Autor> getAutores() {
		return autores;
	}

	public void setAutores(List<Autor> autores) {
		this.autores = autores;
	}
	
	

}

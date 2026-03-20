package service;

import javax.ejb.Stateless;
import javax.persistence.FetchType;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Root;

import modelo.Livro;

@Stateless
public class LivroService extends GenericService<Livro>{
	public LivroService() {
		super(Livro.class);
	}
	
	
	public Livro retornarLivroComAutores(Livro liv) {
		final CriteriaBuilder cBuilder = getEntityManager().getCriteriaBuilder();		
		final CriteriaQuery<Livro> cQuery = cBuilder.createQuery(Livro.class);
    	final Root<Livro> livroRoot = cQuery.from(Livro.class);
    	//programando o inner join entre o livro e os autores
    	//livroRoot.fetch("autores", JoinType.INNER);
    	
    	cQuery.select(livroRoot);
    	cQuery.where(cBuilder.equal(livroRoot, liv));
    	
    	Livro resultado = getEntityManager().createQuery(cQuery).getSingleResult();
    	//tenta pegar os livros com a sessão aberta
    	resultado.getAutores().size();
      	
    	return resultado;
	}
	
	
	
	
	//livroRoot.fetch("autores",JoinType.INNER);
	
	
	
	//resultado.getAutores().size();
}

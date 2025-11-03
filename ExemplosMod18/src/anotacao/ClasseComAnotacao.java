package anotacao;

@PrimeiraAnotacao(value = "Vagner", bairros = {"Ch", "Formosa"}, numerocasa = 10)
public class ClasseComAnotacao {

	@PrimeiraAnotacao(value = "Pereira", bairros = {"Figenia, Serrano"}, numerocasa = 15, valores = 100d)
	private String nome;
	
	@PrimeiraAnotacao(value = "Vagner", bairros = {"Ch", "Formosa"}, numerocasa = 10)
	public ClasseComAnotacao() {
		
	}
}

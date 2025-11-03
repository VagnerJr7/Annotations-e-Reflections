package treinoAnotationReflections;

public class ReflectionsProduto {
	public static void main(String[] args) {
		Class <Produto> clazz = Produto.class;
		
		if(clazz.isAnnotationPresent(AnotacaoProduto.class)) {
			
			AnotacaoProduto anotacao = clazz.getAnnotation(AnotacaoProduto.class);
			
			System.out.println("Categoria do produto: " + anotacao.categoriaProduto());
			System.out.println("Nome do produto: " + anotacao.nomeDoProduto());
			System.out.println("Valor do produto: " + anotacao.valorDoProduto());
			System.out.println("ID do produto: " + anotacao.idDoProduto());
		}
	}
}

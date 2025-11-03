package exercicioAnotacao;

public class ReflectionsAtividade {
	public static void main(String[] args) {
		// Obtém a classe
		Class<TableComAnotacao> clazz = TableComAnotacao.class;
		
		// Verifica se a classe tem anotação
		if (clazz.isAnnotationPresent(AnotacaoT.class)) {
			// Obtém a anotação 
			AnotacaoT anotacao = clazz.getAnnotation(AnotacaoT.class);
			
			// Imprime os valores 
			System.out.println("Username: " + anotacao.username());
			System.out.println("Email: " + anotacao.email());
			System.out.println("Password: " + anotacao.password());
		}
		
		System.out.println(clazz);
	}

}

Na tela de listagem, atributos sensíveis como senha e CPF não devem ser exibidos, pois não são necessários para a consulta.
Devem ser mostradas apenas informações relevantes, como nome, login e e-mail, deixando os demais dados para as telas de cadastro e edição.



\# CODE REVIEW



Apaguei o persistence.xml.exemplo, pois o projeto não utiliza mais essa configuração.



Adicionei validações no ObraService para título, categoria e artista.



Criei ObraServiceTest para verificar se obras inválidas não chegam ao repositório.



Aprendi que é importante separar as responsabilidades entre as camadas e criar testes que realmente verifiquem os comportamentos.



5\. O que vou fazer diferente: Vou adicionar validações no `PerfilService`, retirar a autenticação da tela de login e testar os casos válidos e inválidos, tanto no cadastro quanto na atualização.


## Rede Social para Artistas Visuais Brasileiros

**Autor:** Edinaize Machado Rocha

Projeto de uma plataforma digital voltada à divulgação e valorização da arte brasileira, desenvolvida para permitir que artistas visuais publiquem e organizem suas obras, enquanto usuários interessados em arte podem descobrir artistas, visualizar obras e interagir com as publicações.

## Objetivo

Desenvolver uma plataforma que centralize a publicação, organização e visualização de obras de artistas visuais brasileiros, facilitando a divulgação do trabalho dos artistas e a descoberta de novos conteúdos pelo público interessado em arte.

## Público-alvo

- Artistas visuais brasileiros que desejam divulgar e organizar suas obras.
- Usuários interessados em descobrir, acompanhar e interagir com produções artísticas nacionais.

## Funcionalidades

O sistema deverá permitir:

- Cadastro de usuários
- Autenticação de usuários
- Visualização e edição de perfil
- Criação de perfil de artista
- Publicação de obras por artistas
- Edição e exclusão de obras
- Visualização do feed de publicações
- Visualização do perfil de artistas
- Categorização de obras
- Pesquisa de obras e artistas por nome e categoria
- Curtidas em obras
- Comentários em obras

## Usuários

### Usuário

Pessoa cadastrada que pode navegar pelo feed, visualizar obras, acessar perfis de artistas e interagir com as publicações.

### Artista

Usuário que possui um perfil de artista e pode, além das funcionalidades comuns, publicar, editar e excluir suas próprias obras.

## Principais entidades

- **Usuário:** pessoa cadastrada na plataforma.
- **Artista:** usuário que possui perfil artístico e pode publicar obras.
- **Perfil:** informações de apresentação do usuário, como foto e biografia.
- **Obra:** conteúdo artístico publicado por um artista.
- **Categoria:** classificação utilizada para organizar as obras.
- **Curtida:** interação realizada por um usuário em uma obra.
- **Comentário:** texto publicado por um usuário em uma obra.



## Estrutura do projeto



O projeto será desenvolvido em Java utilizando o NetBeans, seguindo uma organização orientada a objetos.

A estrutura poderá ser organizada em componentes responsáveis pela interface, regras de negócio e gerenciamento dos dados, conforme a evolução da implementação.

## Tecnologias

- Java
- NetBeans

## Requisitos adiados

As seguintes funcionalidades não fazem parte do escopo atual e poderão ser implementadas futuramente:



- Mensagens diretas entre usuários

- Seguir e deixar de seguir perfis

- Feed personalizado "Para Você"

- Notificações

- Detecção de obras geradas por inteligência artificial

- Captura e anexo de imagens durante a publicação de obras



## Status



Projeto em desenvolvimento para a disciplina de Programação Orientada a Objetos.


## Explicação

O construtor apenas com os campos obrigatórios, permite realizar um cadastro rápido quando somente esses dados estão disponíveis.

O construtor com todos os campos permite criar o usuário com o cadastro completo, evitando a necessidade de preencher os demais dados posteriormente com vários `setters`.

## Atividade 15
- Com 10 usuários, tanto a lista quanto o Map são rápidos e a diferença é imperceptível.
- Com 10.000 usuários, a lista fica lenta porque precisa procurar um por um, enquanto o Map é mais eficiente encontra instantaneamente.

## Atividade 23 Task 02

Foram removidos 12 arquivos relacionados à antiga camada DAO,
incluindo GenericDao, GenericIDao, UsuarioDao e JPAUtil.

**Total de linhas removidas: 549.**

## Atividade 24 Task 02
$ git diff --stat
 .../java/br/com/ifba/artista/entity/Artista.java   |  46 +++----
 .../infrastructure/entity/PersistenceEntity.java   |   7 +-
 .../main/java/br/com/ifba/obra/entity/Obra.java    |  91 ++++---------
 .../java/br/com/ifba/perfil/entity/Perfil.java     |  82 +++---------
 .../java/br/com/ifba/usuario/entity/Usuario.java   | 142 +++++----------------
 5 files changed, 95 insertions(+), 273 deletions(-)


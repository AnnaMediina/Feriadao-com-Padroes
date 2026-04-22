# Sistema de Biblioteca com Padrões de Projeto

Este projeto implementa um sistema de gerenciamento de acervo bibliográfico que permite adicionar livros, ordenar o catálogo, notificar universidades observadoras sobre mudanças, controlar acesso via proxy, adaptar sistemas legados, simplificar operações com fachada e decorar livros com características especiais. O objetivo é demonstrar a aplicação de **8 padrões de projeto** em um cenário realista.

## Funcionalidades

- A **biblioteca** é única (Singleton) e mantém uma coleção de livros.
- Os livros possuem título, autor, gênero, ano de publicação e número de páginas.
- Qualquer **universidade** pode se registrar como observadora e receber notificações quando livros são adicionados ou removidos.
- O acervo pode ser ordenado por diferentes critérios (título ou ano de publicação) usando estratégias.
- Um **proxy** controla o acesso: apenas administradores podem realizar operações.
- Um **adaptador** permite integrar universidades com interface antiga (que não implementa o padrão Observer).
- Uma **fachada** simplifica a interação com o sistema, escondendo a complexidade da criação, ordenação e notificação.
- Um **decorator** permite adicionar “enfeites” a livros sem modificar a classe original.
- Uma **fábrica** centraliza a criação de objetos `Livro`.

## Padrões de Projeto Implementados

| Padrão        | Localização                                             | Descrição                                                                                                                                                                      |
| ------------- | ------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **Singleton** | `Biblioteca`                                            | Garante que exista apenas uma instância da biblioteca em toda a aplicação.                                                                                                     |
| **Observer**  | `Subject`, `Observer`, `Universidades`                  | A biblioteca (sujeito) notifica automaticamente todas as universidades (observadoras) quando o acervo sofre alterações.                                                        |
| **Factory**   | `LivroFactory`                                          | Centraliza a criação de objetos `Livro`, permitindo futuras alterações sem impactar o restante do código.                                                                      |
| **Proxy**     | `AcessoInterface`, `UsuarioProxy`, `AcaoReal`           | Controla o acesso ao sistema: o proxy verifica se o usuário é administrador antes de permitir a operação real.                                                                 |
| **Adapter**   | `AdaptadorUniversidade`, `UniversidadeAntiga`           | Converte a interface `Observer` (método `update`) para a interface da universidade legada (método `notificar`), permitindo sua integração sem modificações.                    |
| **Facade**    | `BibliotecaFachada`                                     | Oferece métodos simples como `adicionar`, `adicionarDecorado`, `adicionarObservador` e `escolherEstrategia`, ocultando a complexidade do Singleton, da fábrica e da ordenação. |
| **Strategy**  | `SortStrategy`, `OrdenarTitulo`, `OrdenarAnoPublicacao` | Permite trocar o algoritmo de ordenação do acervo em tempo de execução (ex.: ordenar por título ou por ano de publicação).                                                     |
| **Decorator** | `DecoradorLivros`, `Decorado`                           | Adiciona dinamicamente um comportamento extra a um livro (no exemplo, o título ganha umsufixo decorativo) sem alterar a classe `Livro`.                                        |

## Estrutura do Código

### Classes principais

- `Main`: contém o fluxo de demonstração (cria proxy, fachada, universidades, adaptador, livros e exibe resultado).
- `Livro`: representa uma obra (título, autor, etc.).
- `Biblioteca` (Singleton + Subject): gerencia o acervo e as notificações.
- `Universidades` (Observer): implementa a notificação padrão.
- `UniversidadeAntiga` e `AdaptadorUniversidade`: demonstração do Adapter.
- `LivroFactory`: cria livros.
- `UsuarioProxy`, `AcaoReal`, `AcessoInterface`: implementam o Proxy.
- `SortStrategy`, `OrdenarTitulo`, `OrdenarAnoPublicacao`: implementam o Strategy.
- `BibliotecaFachada`: Facade que unifica as operações.
- `DecoradorLivros`, `Decorado`: Decorator que modifica o título do livro.

### Fluxo de execução (Main)

1. Um proxy de usuário verifica se o operador é administrador.
2. A fachada da biblioteca é instanciada.
3. Universidades comuns e uma universidade antiga (adaptada) são criadas e registradas como observadoras.
4. A estratégia de ordenação é definida (`OrdenarAnoPublicacao`).
5. Dois livros são adicionados: um normal e um decorado.
6. As universidades são notificadas automaticamente.
7. A lista final de livros é exibida.

### Exemplo de saída esperada:

Operação permitida!
Universidade de São Paulo recebeu a notificação: Livro adicionado
Universidade Federal do Rio de Janeiro recebeu a notificação: Livro adicionado
Universidade Federal do Rio Grande do Sul recebeu a notificação: Livro adicionado
Universidade Federal do Paraná recebeu a notificação: Livro adicionado
Universidade de São Paulo recebeu a notificação: Livro adicionado
Universidade Federal do Rio de Janeiro recebeu a notificação: Livro adicionado
Universidade Federal do Rio Grande do Sul recebeu a notificação: Livro adicionado
Universidade Federal do Paraná recebeu a notificação: Livro adicionado
Livros cadastrados: [O Senhor dos Anéis, A culpa é das estrelas com decoração]

# Java Buscador de CEP

Aplicacao Java de console para consultar um CEP na API do ViaCEP e salvar o resultado em um arquivo JSON.

O projeto foi organizado no padrao MVC para separar melhor as responsabilidades entre entrada/saida, controle do fluxo e regras de negocio.

## Objetivo

Este projeto tem como foco praticar:

- consumo de API HTTP com `HttpClient`
- desserializacao de JSON com `Gson`
- gravacao de arquivos JSON
- organizacao de codigo com o padrao MVC

## Arquitetura MVC

O projeto esta dividido em tres camadas principais:

- `model`: contem a regra de negocio e acesso aos dados
- `view`: responsavel pela interacao com o usuario no console
- `controller`: coordena o fluxo da aplicacao

### Estrutura

```text
src/
|-- Buscador.java
|-- controller/
|   |-- BuscadorController.java
|-- model/
|   |-- ConsultaCep.java
|   |-- Endereco.java
|   |-- GeradorDeArquivo.java
|-- view/
|   |-- BuscadorView.java
```

## Fluxo de execucao

1. A classe `Buscador` inicia a aplicacao.
2. O `BuscadorController` solicita ao usuario um CEP pela `view`.
3. O `ConsultaCep` faz a requisicao para a API do ViaCEP.
4. O JSON retornado e convertido em um objeto `Endereco`.
5. A `view` exibe o endereco no console.
6. O `GeradorDeArquivo` salva os dados em um arquivo `.json`.

## Tecnologias utilizadas

- Java
- API `java.net.http.HttpClient`
- Gson `2.10.1`
- ViaCEP

## Como executar

### Pre-requisitos

- Java 17 ou superior instalado

### Compilar

```powershell
javac -cp lib\gson-2.10.1.jar -d out src\Buscador.java src\controller\BuscadorController.java src\view\BuscadorView.java src\model\ConsultaCep.java src\model\GeradorDeArquivo.java src\model\Endereco.java
```

### Executar

```powershell
java -cp out;lib\gson-2.10.1.jar Buscador
```

## Exemplo de uso

```text
Digite um numero de CEP para consulta:
01001000
Endereco[cep=01001-000, logradouro=Praca da Se, complemento=lado impar, bairro=Se, localidade=Sao Paulo, uf=SP]
Arquivo 01001-000.json gerado com sucesso.
```

## Saida gerada

Ao consultar um CEP valido, a aplicacao cria um arquivo JSON no diretorio raiz do projeto com o nome do CEP retornado pela API.

Exemplo:

```text
01001-000.json
```

## Melhorias futuras

- validar o formato do CEP antes da consulta
- tratar respostas de CEP inexistente com mais detalhe
- criar testes automatizados
- desacoplar ainda mais a entrada de dados para facilitar testes

## Autor

Projeto desenvolvido por Vinicius Carvalho.
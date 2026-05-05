# Tratamento de Exceções - Carreira Java Alura

Este projeto contém três exercícios práticos focados no tratamento de exceções em Java, abordando o uso de blocos try/catch, criação de exceções personalizadas e integração com APIs externas.

## 🎯 Objetivos

- **Compreender a importância do bloco try/catch** para tratamento adequado de exceções
- **Reconhecer diferentes tipos de exceções** que podem surgir no código
- **Criar exceções personalizadas** para lidar com casos específicos
- **Implementar boas práticas** de tratamento de erros em Java

## 📋 Exercícios

### Exercicio 001 - Divisão com Tratamento de Exceção
Programa que solicita dois números ao usuário e realiza a divisão, tratando a exceção `ArithmeticException` quando o divisor é zero.

**Conceitos abordados:**
- Bloco try/catch básico
- Tratamento de ArithmeticException
- Validação de entrada numérica

### Exercicio 002 - Validação de Senha
Programa que valida username e senha com critérios específicos, lançando exceção personalizada `SenhaInvalidaException` quando os requisitos não são atendidos.

**Conceitos abordados:**
- Criação de exceções personalizadas
- Validação de entrada com regex
- Tratamento de múltiplas exceções
- Critérios de senha forte (mínimo 8 caracteres, letras maiúsculas/minúsculas, números e caracteres especiais)

### Exercicio 003 - Consulta à API do GitHub
Programa que consulta informações de um usuário do GitHub através da API pública, lançando exceção personalizada `ErroConsultaGitHubException` quando o usuário não é encontrado.

**Conceitos abordados:**
- Integração com APIs HTTP externas (Java 11+ HttpClient)
- Tratamento de códigos de status HTTP
- Exceções personalizadas que estendem RuntimeException
- Tratamento específico vs tratamento genérico de exceções

## 🛠 Tech Stack

- **Language**: Java 11+ (requerido para HttpClient)
- **Build Tool**: Gradle 8.x
- **Testing**: JUnit 5 (Jupiter)
- **HTTP Client**: Java 11+ HttpClient (built-in)
- **Package Manager**: Gradle

## 📦 Pré-requisitos

- **Java JDK 11 ou superior** (necessário para o uso de HttpClient)
- **Gradle 8.x** (ou usar o wrapper incluído)
- **Git** (para clonar o repositório)

## 🚀 Getting Started

### 1. Clone o Repositório

```bash
git clone <url-do-repositorio>
cd Desafio005
```

### 2. Compile o Projeto

Usando o Gradle wrapper (recomendado):

```bash
./gradlew build
```

Ou se tiver Gradle instalado globalmente:

```bash
gradle build
```

### 3. Execute o Programa

```bash
./gradlew run
```

Ou compile e execute manualmente:

```bash
./gradlew build
java -jar build/libs/Desafio005-1.0-SNAPSHOT.jar
```

### 4. Escolha o Exercício

Ao executar o programa, você verá um menu interativo:

```
Escolha o exercicio: 
1 - Divisão com tratamento de exceção
2 - Validação de senha
3 - Consulta à API do GitHub
```

Digite o número do exercício desejado e siga as instruções no terminal.

## 🏗 Arquitetura

### Estrutura de Diretórios

```
Desafio005/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── br/
│   │           └── com/
│   │               └── api/
│   │                   ├── Main.java              # Ponto de entrada do programa
│   │                   ├── exceptions/            # Exceções personalizadas
│   │                   │   ├── SenhaInvalidaException.java
│   │                   │   └── ErroConsultaGitHubException.java
│   │                   ├── models/                # Modelos de dados
│   │                   │   └── User.java
│   │                   └── services/              # Lógica dos exercícios
│   │                       ├── Ex001.java         # Divisão com try/catch
│   │                       ├── Ex002.java         # Validação de senha
│   │                       └── ex003.java         # Consulta GitHub API
│   └── test/
│       └── java/                           # Testes unitários
├── build.gradle.kts                        # Configuração Gradle
├── settings.gradle.kts                     # Configuração do projeto
├── gradlew                                 # Gradle wrapper (Unix)
├── gradlew.bat                             # Gradle wrapper (Windows)
└── README.md                               # Este arquivo
```

### Fluxo de Execução

```
Main.main()
    ↓
Scanner lê escolha do usuário
    ↓
Switch case seleciona exercício
    ↓
[Ex001 | Ex002 | Ex003].exercicioX()
    ↓
Executa lógica específica com tratamento de exceções
```

## 📝 Detalhes dos Exercícios

### Exercicio 001 - Divisão

**Código-fonte:** `src/main/java/br/com/api/services/Ex001.java`

**Funcionalidade:**
- Solicita dois números inteiros ao usuário
- Realiza a divisão do primeiro pelo segundo
- Trata `ArithmeticException` quando o divisor é zero
- Exibe mensagem de erro amigável e solicita nova tentativa

**Exceção tratada:**
```java
catch (ArithmeticException e) {
    System.err.println("Erro: divisão por zero não é permitida!");
    System.err.println("Tente novamente!");
}
```

**Exemplo de uso:**
```
Digite o primeiro número: 10
Digite o segundo número: 0
Erro: divisão por zero não é permitida!
Tente novamente!
```

### Exercicio 002 - Validação de Senha

**Código-fonte:** `src/main/java/br/com/api/services/Ex002.java`

**Funcionalidade:**
- Valida username (mínimo 6 caracteres)
- Valida senha com múltiplos critérios:
  - Mínimo 8 caracteres
  - Pelo menos 1 letra minúscula
  - Pelo menos 1 letra maiúscula
  - Pelo menos 1 número
  - Pelo menos 1 caractere especial
- Lança `SenhaInvalidaException` para cada validação falha
- Cria objeto User se todas validações passarem

**Exceção personalizada:**
```java
public class SenhaInvalidaException extends RuntimeException {
    private String mensagem;
    
    public SenhaInvalidaException(String mensagem) {
        this.mensagem = mensagem;
    }
    
    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
```

**Exemplo de uso:**
```
Digite o Username: joao
Username deve ter pelo menos 6 caracteres
```

```
Digite o Username: joaosilva
Digite a Senha: 12345678
Senha deve conter pelo menos 1 letra minuscula, 1 letra maiuscula e 1 numero.
```

```
Digite o Username: joaosilva
Digite a Senha: Senha123
Senha deve conter ao menos 1 caracter especial.
```

```
Digite o Username: joaosilva
Digite a Senha: Senha123@
Parabéns, usuário joaosilva criado com sucesso!
```

### Exercicio 003 - Consulta à API do GitHub

**Código-fonte:** `src/main/java/br/com/api/services/ex003.java`

**Funcionalidade:**
- Solicita nome de usuário do GitHub
- Faz requisição HTTP GET para `https://api.github.com/users/{username}`
- Verifica código de status HTTP
- Lança `ErroConsultaGitHubException` se usuário não encontrado (status != 200)
- Exibe dados do usuário se encontrado
- Tratamento específico para exceção personalizada e genérico para outras exceções

**Exceção personalizada:**
```java
public class ErroConsultaGitHubException extends RuntimeException {
    public ErroConsultaGitHubException(String message) {
        super(message);
    }
    
    public ErroConsultaGitHubException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

**Tratamento de exceções:**
```java
try {
    // Requisição HTTP
    if (response.statusCode() == 200) {
        // Sucesso
    } else {
        throw new ErroConsultaGitHubException("Usuário não encontrado");
    }
} catch (ErroConsultaGitHubException e) {
    // Tratamento específico
    IO.println("Erro ao consultar usuário: " + e.getMessage());
} catch (Exception e) {
    // Tratamento genérico
    IO.println("Ocorreu um erro inesperado: " + e.getMessage());
}
```

**Exemplo de uso:**
```
Digite o nome do usuário do Github: octocat
Usuário encontrado com sucesso!
{"login":"octocat","id":583231,...}
```

```
Digite o nome do usuário do Github: usuarioinexistente123456
Erro ao consultar usuário: Usuário 'usuarioinexistente123456' não encontrado no GitHub.
Por favor, verifique se o nome do usuário está correto e tente novamente.
```

## 🧪 Testes

Para executar os testes unitários:

```bash
./gradlew test
```

Os resultados dos testes estarão em:
- `build/reports/tests/test/index.html` (relatório HTML)

## 🔧 Configuração

### build.gradle.kts

O arquivo de configuração do Gradle inclui:

```kotlin
plugins {
    id("java")
}

group = "br.com.api"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}
```

## 📚 Conceitos Aprendidos

### 1. Bloco try/catch

```java
try {
    // Código que pode lançar exceção
} catch (TipoDeExcecao e) {
    // Tratamento da exceção
}
```

### 2. Exceções Personalizadas

```java
public class MinhaExcecao extends RuntimeException {
    public MinhaExcecao(String mensagem) {
        super(mensagem);
    }
}
```

### 3. Lançando Exceções

```java
if (condicao) {
    throw new MinhaExcecao("Mensagem de erro");
}
```

### 4. Múltiplos Blocos catch

```java
try {
    // código
} catch (ExcecaoEspecifica e) {
    // tratamento específico
} catch (Exception e) {
    // tratamento genérico
}
```

### 5. Java 11+ HttpClient

```java
HttpClient client = HttpClient.newHttpClient();
HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("https://api.exemplo.com"))
    .build();
HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
```

## 🤝 Contribuindo

Este é um projeto educacional da carreira Java da Alura. Sinta-se à vontade para:
- Adicionar novos exercícios de tratamento de exceções
- Melhorar a validação de senhas
- Adicionar mais testes unitários
- Implementar tratamento de exceções mais robusto

## 📄 Licença

Este projeto é parte do material educacional da Alura e está disponível para fins de aprendizado.

## 🎓 Recursos Adicionais

- [Documentação Java - Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/)
- [GitHub API Documentation](https://docs.github.com/en/rest)
- [Java 11 HttpClient Guide](https://openjdk.org/groups/net/httpclient/intro.html)

## 📞 Suporte

Para dúvidas sobre os exercícios, consulte o fórum da Alura ou a documentação oficial do Java.

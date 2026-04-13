# Password Generator Web API
Uma API de alta confiabilidade projetada para geração e análise de força de senhas customizáveis. O projeto foca em segurança criptográfica e princípios de Clean Architecture para garantir que sistemas externos possam delegar a criação de credenciais seguras de forma eficiente.

## Foco Principal

- Segurança Criptográfica: Uso da classe java.security.SecureRandom em vez do Random padrão. Isso garante que as senhas sejam geradas com entropia suficiente para serem resistentes a ataques de predição.

- Algoritmo de Fisher-Yates: Implementação de shuffle manual para garantir uma distribuição uniforme dos caracteres, evitando vieses estatísticos na posição dos símbolos e números.

- Garantia de Requisitos (Inatibilidade): O método initPassword() assegura que, se o usuário solicitar um número, a senha terá pelo menos um número antes de preencher o restante, resolvendo o problema comum de "probabilidade de sorte" em geradores simples.

- Validação de Domínio: Regras de negócio rigorosas (mínimo de 8 e máximo de 255 caracteres) aplicadas diretamente na camada de domínio para prevenir estados inválidos.

## Stack Técnica
- **Java 17/21**: Utilizando Records para configurações e Streams para manipulação de dados.

- **Spring Boot 3**: Implementação de REST Controllers e tratamento global de exceções.

- **Maven**: Gestão de dependências e build lifecycle.

## Arquitetura do Sistema

```mermaid
sequenceDiagram
  participant API as REST Controller
  participant Service as PasswordService
  participant Domain as PasswordGenerator
  participant Validator as StrengthValidator

  API->>Service: Solicita geração (Config)
  Note over Domain: Valida limites (8-255 chars)
  Service->>Domain: Novo Generator(Config)
  Domain->>Domain: initPassword() (Garante 1 char de cada tipo)
  Domain-->>Service: Senha Gerada
  Service->>Validator: Analisa Força (Entropia)
  Validator-->>Service: Score & Feedback
  Service-->>API: Response DTO
```

## Roadmap
- Rate Limiting: Implementação planejada com Bucket4j ou Spring Cloud Gateway para mitigar ataques de força bruta e garantir disponibilidade (DDoS protection).
- Análise de Entropia: Integração com bibliotecas como zxcvbn4j para fornecer um feedback realista sobre o tempo estimado de quebra da senha

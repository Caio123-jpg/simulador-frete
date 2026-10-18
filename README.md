# Simulador de Frete

API REST simples, feita com Spring Boot, para praticar o cálculo de frete e testar endpoints pelo Swagger.

## Requisitos

- Java 17 ou superior

## Como executar

Na raiz do projeto, execute no PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

O servidor inicia em `http://localhost:8080`.

## Swagger

Com o servidor em execucao, abra:

`http://localhost:8080/swagger-ui/index.html`

Use o endpoint `POST /api/frete` com um corpo como:

```json
{
  "pesoKg": 2,
  "expresso": true
}
```

O cálculo atual usa frete base de 15, custo de 5 por quilo e prazo normal de 5 dias. O envio expresso multiplica o valor por 1,5 e tem prazo de 2 dias. Para o exemplo acima, a resposta inclui valor `37.5`, prazo de `2` dias e tipo `Envio Expresso!`.

## Testes

Para executar os testes automatizados:

```powershell
.\mvnw.cmd test
```

Os testes cobrem as duas regras de cálculo no serviço e uma chamada HTTP ao endpoint de frete.

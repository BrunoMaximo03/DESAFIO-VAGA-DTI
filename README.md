# DESAFIO-VAGA-DTI

Sistema para cadastro de alunos, notas e frequencia, com calculo automatico de:
- media de notas por aluno
- media da turma por disciplina
- media geral da turma
- alunos acima da media geral da turma
- alunos com frequencia abaixo de 75%

## Tecnologias
- Java 17
- Spring Boot 4
- Maven Wrapper
- React
- Vite
- Node.js

## Estrutura do Projeto
- Backend: pasta src
- Frontend: pasta frontend

## Como Executar o Sistema
### 1. Pre-requisitos
- Java 17+ instalado
- Node.js 20+ instalado
- npm instalado

### 2. Subir o backend (Spring)
Na raiz do projeto:

```powershell
./mvnw.cmd spring-boot:run
```

Backend disponivel em:
- http://localhost:8080

### 3. Subir o frontend (React)
Em outro terminal:

```powershell
cd frontend
npm install
npm run dev
```

Frontend disponivel em:
- http://localhost:5173

Observacao:
- O frontend usa proxy no Vite para encaminhar chamadas /api para http://localhost:8080.

## Endpoint Principal
- POST /api/relatorios/alunos

Exemplo de body:

```json
{
  "alunos": [
    {
      "nome": "Joao",
      "notas": [7, 8, 6, 9, 10],
      "frequenciaPercentual": 80
    },
    {
      "nome": "Maria",
      "notas": [7, 8, 6, 9, 10],
      "frequenciaPercentual": 70
    }
  ]
}
```

## Premissas Assumidas
- Cada aluno deve possuir exatamente 5 notas (uma por disciplina).
- Cada nota deve estar no intervalo de 0 a 10.
- A frequencia deve estar no intervalo de 0 a 100.
- A lista de alunos nao pode ser vazia.
- Alunos com frequencia menor que 75% entram na lista de atencao.
- Quando nao houver alunos em uma lista de atencao, a API retorna lista vazia.

## Decisoes de Projeto
- Separacao por camadas: controller, service e dto para manter organizacao e clareza.
- Uso de DTOs para entrada e saida da API, evitando acoplamento com entidades de persistencia.
- Validacoes de regra de negocio centralizadas no service.
- Retorno de erro de validacao com status 400 no controller.
- Frontend em React separado do backend para facilitar manutencao e evolucao.
- Renomeacao de classes, metodos e variaveis para portugues para facilitar apresentacao tecnica.

## O que mais e importante sobre o projeto
- O sistema atualmente processa os dados em memoria (sem banco de dados), adequado ao escopo do desafio.
- Existe teste automatizado da regra principal de negocio no backend.
- Build de backend e frontend validado localmente.

## Como rodar testes
Na raiz:

```powershell
./mvnw.cmd test
```

## Melhorias Futuras
- Adicionar persistencia em banco de dados.
- Adicionar testes de integracao para controller.
- Adicionar autenticacao para acesso ao sistema.
- Adicionar exportacao de relatorio em CSV/PDF.

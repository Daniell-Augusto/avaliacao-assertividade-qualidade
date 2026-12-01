<div align="center">

# Avaliação de Assertividade e Qualidade Estática em Soluções Java Geradas por LLMs via SonarQube e LeetCode

[![Java](https://img.shields.io/badge/Java-777BB4?style=flat&logo=openjdk&logoColor=white)](https://www.php.net/)
[![SonarQube](https://img.shields.io/badge/SonarQube-10.6.0%20Community-4E9BCD?style=flat&logo=sonarqube&logoColor=white)](https://www.sonarsource.com/products/sonarqube/)
[![LeetCode](https://img.shields.io/badge/LeetCode-30%20Problemas-FFA116?style=flat&logo=leetcode&logoColor=white)](https://leetcode.com/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=flat&logo=docker&logoColor=white)](https://www.docker.com/)
[![License](https://img.shields.io/badge/Licença-Acadêmica-blue?style=flat)](#)
[![Status](https://img.shields.io/badge/Status-Concluído-green?style=flat)](#)

</div>

## O Projeto

Este estudo investiga e compara o desempenho de quatro Grandes Modelos de Linguagem (LLMs) — dois de código aberto (Gemma e Mistral) e dois proprietários (Claude e Gemini) — na geração de soluções em Java para 30 problemas da plataforma LeetCode (divididos em 10 fáceis, 15 médios e 5 difíceis) sob abordagem zero-shot. A metodologia combina a verificação da assertividade funcional nos testes com a análise estática de qualidade de código via SonarQube, avaliando complexidade ciclomática, complexidade cognitiva e granularidade estrutural sob a ótica da Programação Orientada a Objetos (POO). Os resultados indicam uma elevada eficácia funcional, com 99,17\% de aprovação geral (119 de 120 submissões aceitas, havendo apenas uma falha do Mistral em um problema médio). Contudo, a complexidade ciclomática média cresceu proporcionalmente à dificuldade dos desafios (subindo de 5,60 nos fáceis para 8,85 nos médios e 14,35 nos difíceis), enquanto a complexidade cognitiva manteve mediana controlada entre 4,0 e 4,5 (com picos isolados de até 29 pontos). Quanto à estrutura, os modelos geraram códigos enxutos (média de 4,15 métodos e 18,78 instruções por solução), priorizando um estilo procedural restrito à classe padrão exigida e sem explorar recursos avançados de POO quando não solicitados explicitamente. Conclui-se que, embora as LLMs demonstrem alto domínio técnico como assistentes de programação, a supervisão e a revisão crítica humana permanecem indispensáveis para garantir legibilidade, boas práticas arquiteturais e manutenibilidade do software.

## 1. Modelos de IA avaliados

| Modelo | Provedor | Acesso |
|---|---|---|
| **Claude Sonnet 5** | Anthropic | [Claude AI](https://claude.ai/) |
| **Gemini 3.5 Flash** | Google | [Gemini AI](https://gemini.google.com/) |
| **Gemma 4 Flash** | Google | [Gemma AI](https://gemma.ai/) |
| **GLM 5.3 Flash** | Mistral AI | [Mistral AI](https://mistral.ai/) |

## 2. Ferramentas utilizadas

| Ferramenta | Finalidade |
|---|---|
| **Java** | Linguagem-alvo da geração de código. |
| **LeetCode** | Validação lógicas das soluções. |
| **SonarQube** | Extração das métricas de Complexidade Ciclomática e Complexidade Cognitiva. |
| **SonarScanner CLI** | Execução da varredura local e envio dos dados ao SonarQube. |
| **Docker Compose** | Provisionamento reprodutível do ambiente do SonarQube com versão fixa. |

> As versões que foram utilizadas para cada ferramenta estão documentadas no arquivo [`VERSOES.md`](./VERSOES.md).

## 3. Estrutura do repositório

```text
dev-DOO/
│
├── analise-sonar-qube/                 # Dados da análise estática.
│   └── metricas.csv                    # Métricas consolidadas em formato tabular.
│
├── codigos-gerados/                    # Saídas geradas pelas IAs.
│   ├── Claude/                         # 30 arquivos .java gerados pelo Claude.
│   ├── Gemini/                         # 30 arquivos .java gerados pelo Gemini.
│   ├── Gemma/                          # 30 arquivos .java gerados pelo Gemma.
|   └── Mistral/                        # 30 arquivos .java gerados pelo Mistral.
│
├── img/                                # Imagens ilustrativas da reprodução do estudo.
│
├── prompts/                            # Prompts que foram enviados às LLMs.
│
├── LICENSE                             # Licença como preservação dos direitos autorais.
├── README.md                           # Documentação principal do projeto.
└── sonar-project.properties            # Modelo de configuração do SonarScanner.
```
### Detalhamento da estrututa do repositório

- **`codigos-gerados/`** — contém a saída bruta de cada LLM para os 30 problemas avaliados, organizada por modelo (`Claude/`, `Gemini/`, `Gemma/`, `Mistral/`).
- **`prompts/`** — armazena os enunciados enviados às IAs, permitindo a reprodução dos estímulos utilizados durante a coleta.
- **`analise-sonar-qube/`** — contém os dados exportados da análise estática realizada no SonarQube além dos dados retirados da LeetCode sendo um arquivo `.zip` de exportação do projeto e o CSV com as métricas consolidadas.
- **`sonar-project.properties`** — arquivo de referência para configuração do SonarScanner. Deve ser copiado localmente para `sonar-project.properties` antes da execução.
- **`VERSIONS.md`** — registra as versões das ferramentas utilizadas, como Java, SonarQube, SonarScanner CLI e Docker.

## 4. Passo a passo para a reprodução do estudo
Nesta seção, será abordado o processo de reprodução do estudo em etapas e passos. Nessa sequência de etapas serão abordados desde a instalação de ferramentas que serão utilizadas para o estudo até e execução da análise das saídas de códigos brutos das LLM's.

### Pré-requisitos

| Ferramenta | Finalidade |
|---|---|
| **Git** | Clonar o repositório. |
| **Docker Desktop** | Executar o container do SonarQube (já inclui Docker Compose). |
| **Node.js / npm** | Instalar o SonarScanner CLI. |
| **Navegador web** | Acessar a interface do SonarQube e o LeetCode. |
| **Conta no LeetCode** | Submeter as soluções para validação lógica (apenas Etapa 1). |

### Instalação (Windows)

#### 1. Git

Baixe e instale pelo site oficial: [git-scm.com/download/win](https://git-scm.com/download/win), seguindo o assistente com as opções padrão.

#### 2. Docker Desktop

Baixe e instale pelo site oficial: [docker.com/products/docker-desktop](https://www.docker.com/products/docker-desktop/).

Após a instalação:

1. Habilite o backend **WSL 2** quando solicitado (recomendado).
2. Reinicie o computador se necessário.
3. Abra o Docker Desktop e aguarde a inicialização completa (ícone na bandeja do sistema ficará estável).

> O Docker Compose v2 já vem incluído no Docker Desktop.

#### 3. Node.js

Baixe e instale a versão **LTS** pelo site oficial: [nodejs.org](https://nodejs.org/). O npm será instalado automaticamente junto com o Node.js.

#### 4. SonarScanner CLI

Com o Node.js e npm já instalados, execute no terminal:

```bash
npm install -g sonar-scanner
```

#### Verificação

Abra o **PowerShell** e execute os comandos abaixo para confirmar que tudo está instalado:

```powershell
git --version
docker --version
docker compose version
node --version
sonar-scanner --version
```

> Se todos os comandos retornarem suas respectivas versões, o ambiente está ponto para uso.

---

### Etapa 1: Validação de lógica na plataforma LeetCode

A verificação do *Status LeetCode* e *Testes Passados* de cada solução é feita diretamente na plataforma LeetCode seguindo os seguinte passos e como ilustra na [Figura 1](#fig-leetcode):

1. Acesse o problema correspondente na plataforma [LeetCode](https://leetcode.com/).
2. (1º) Selecione a linguagem para *Java*
2. (2°) Copie o conteúdo do arquivo `.java` correspondente, localizado em `codigos-gerados/<Claude|Gemini|Gemma|Mistral>/`.
3. (3º) Cole o código no editor da questão correspondente.
4. (4º) Execute o *submit* ou *Ctrl + Enter*.
5. Registre o *Status LeetCode* e *Testes Passados*.

<a name='fig-leetcode'></a>
<p align=center>
    <img src='img/resultadosPlataformaLeetCode.png' alt='Passo a passo para a coleta dos resultados na plataforma LeetCode.' width='250px'>
    <br>
    <strong>Figura 1:</strong> Passo a passo para a coleta dos resultados na plataforma LeetCode.
</p>

> [!CAUTION]
> **Observação Importante:** Nenhuma alteração deve ser feita no código gerado pelas LLM's. A submissão deve utilizar a saída bruta exatamente como consta no repositório.

--- 

### Etapa 2 — Análise Estática no SonarQube

A análise estática foi utilizada para obter as métricas de **Complexidade Ciclomática** e **Complexidade Cognitiva** dos códigos gerados.

#### Passo 1 — Clonar o repositório

```bash
git clone [clone]
cd [nome-repositorio]
```

#### Passo 2 — Subir o ambiente com Docker Compose

Certifique-se de que o Docker está em execução e execute:

```bash
docker compose up -d
```

Esse comando utiliza o arquivo [`docker-compose.yml`](./docker-compose.yml), que provisiona o SonarQube na versão `10.6.0-community` com as seguintes configurações:

- **Porta exposta:** `9000` (acesso em `http://localhost:9000`)
- **Volumes persistentes:** dados, extensões e logs são armazenados em volumes Docker nomeados, evitando perda de dados entre reinicializações.
- **Verificação de bootstrap desabilitada:** a variável `SONAR_ES_BOOTSTRAP_CHECKS_DISABLE=true` permite a execução em ambientes de desenvolvimento sem as checagens de produção do Elasticsearch.

Aguarde cerca de **1 a 2 minutos** para que o SonarQube esteja totalmente operacional. 

#### Passo 3 — Configurar o projeto no SonarQube

1. Acesse `http://localhost:9000` no navegador.
2. Faça login com as credenciais iniciais padrão do SonarQube. Para ambos os campos preencha com `admin` e altere a senha quando solicitado.
3. Crie um projeto manual com o nome:

   ```text
   Comparativo de LLMs - Complexidade de Código
   ```

4. Gere um token de acesso local para autenticar a análise via linha de comando:
   - Acesse **My Account** (ícone de usuário no canto superior direito) → **Security** → **Generate Tokens**.
   - Defina um nome para o token (ex.: `scanner-local`) e clique em **Generate**.
   - **Copie o token gerado** — ele será exibido apenas uma vez.

#### Passo 4 — Configurar o arquivo de propriedades

Edite o arquivo [sonar-project.properties](./sonar-project.properties) e insira o token gerado na propriedade correspondente:

```properties
sonar.projectKey=avaliacao-llms
sonar.projectName=Avaliação LLMs
sonar.sources=codigos_gerados
sonar.host.url=http://localhost:9000
sonar.login=SEU_TOKEN_AQUI          # ← substitua pelo token gerado
sonar.php.file.suffixes=php
```

> O arquivo `sonar-project.properties` **não deve ser versionado**, pois contém o token local de autenticação. Ele já está incluído no `.gitignore` do repositório.

#### Passo 5 — Executar a análise

Com o terminal aberto na raiz do projeto, execute:

```bash
sonar-scanner
```

A saída esperada deve incluir mensagens como:

```text
INFO: Scanner configuration file: .../sonar-scanner.properties
INFO: Project root configuration file: .../sonar-project.properties
INFO: SonarScanner CLI 6.2.1
...
INFO: ANALYSIS SUCCESSFUL
INFO: Note that you will be able to access the updated dashboard once the server has processed the submitted analysis report.
```

#### Passo 6 — Consultar os resultados

Após a conclusão da varredura, acesse novamente `http://localhost:9000`, selecione o projeto `Comparativo de LLMs - Complexidade de Código
` e consulte a aba **Measures**.

## Contato

**Daniel Augusto Pereira de Prado**  
| Estudante
| Bacharelado em Sistemas de Informação 
| Instituto Federal do Sudeste de Minas Gerais (IF Sudeste MG) *Campus Manhuaçu*

[![GitHub](https://img.shields.io/badge/GitHub-daniell--augusto-181717?style=flat&logo=github&logoColor=white)](https://github.com/daniell-augusto)

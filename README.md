<div align="center">

# Título

[![Java](https://img.shields.io/badge/Java-777BB4?style=flat&logo=openjdk&logoColor=white)](https://www.php.net/)
[![SonarQube](https://img.shields.io/badge/SonarQube-10.6.0%20Community-4E9BCD?style=flat&logo=sonarqube&logoColor=white)](https://www.sonarsource.com/products/sonarqube/)
[![LeetCode](https://img.shields.io/badge/LeetCode-30%20Problemas-FFA116?style=flat&logo=leetcode&logoColor=white)](https://leetcode.com/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=flat&logo=docker&logoColor=white)](https://www.docker.com/)
[![License](https://img.shields.io/badge/Licença-Acadêmica-blue?style=flat)](#)
[![Status](https://img.shields.io/badge/Status-Pendente-red?style=flat)](#)

</div>

## Sumário

- [Sobre o projeto](#-sobre-o-projeto)
- [1. Modelos e ferramentas avaliadas](#-modelos-e-ferramentas-avaliadas)
- [2. Estrutura do repositório](#-estrutura-do-repositório)
- [3. Passo a passo para reprodução do estudo](#-passo-a-passo-para-reprodução-do-estudo)

## 2. Estrutura do repositório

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
├── prompts/                            # Prompts que foram enviados às LLMs.
│
├── LICENSE                             # Licença como preservação dos direitos autorais.
├── README.md                           # Documentação principal do projeto.
└── sonar-project.properties            # Modelo de configuração do SonarScanner.
```

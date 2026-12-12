# Guia de Implantação e Execução (Deploy) — StudyHub

## 1. Pré-requisitos
Para executar o sistema localmente, o computador precisa ter instalados:
- **Java JDK / JRE 17** ou superior (OpenJDK 17+).
- **Docker Desktop** (para subir o banco de dados PostgreSQL já configurado).

---

## 2. Subindo o Banco de Dados (PostgreSQL via Docker)
1. Abra o **Docker Desktop** e aguarde o motor do Docker inicializar.
2. Extraia o arquivo `.zip` da entrega em uma pasta de sua preferência.
3. Abra o terminal (PowerShell ou CMD) dentro da pasta extraída (onde está o arquivo `docker-compose.yml`) e execute:
   ```bash```
   docker compose up -d

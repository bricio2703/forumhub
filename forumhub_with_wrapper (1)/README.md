# FórumHub — Projeto com mvnw que baixa Maven automaticamente

Este projeto vem com um script `mvnw` (Linux/macOS) e `mvnw.cmd` (Windows) que baixam o Apache Maven (3.9.6) na primeira execução e depois o reutilizam, assim você não precisa instalar o Maven globalmente.

## Executando

No Linux/macOS:
```bash
cd forumhub_with_wrapper
chmod +x mvnw
./mvnw -v
./mvnw spring-boot:run
```

No Windows (PowerShell):
```powershell
.\mvnw.cmd -v
.\mvnw.cmd spring-boot:run
```

## Perfis de banco de dados

- Default: **H2 (em memória)** — pronto para testes rápidos.
- Prod: **PostgreSQL** — rode com `-Dspring.profiles.active=prod` e configure `application-prod.properties`.


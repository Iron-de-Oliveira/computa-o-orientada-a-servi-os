# projeto-cos — Microsserviços ms-disciplina e ms-tarefa

Este README descreve como construir e rodar os microsserviços usando Podman/podman-compose ou Docker como alternativa.

Passos principais
- Instalar Podman (ou usar Docker como alternativa). 
- Construir imagens com `podman build` (ou `docker build`).
- Testar serviços isoladamente com `podman run` (ou `docker run`).
- Subir os dois serviços integrados com `podman-compose up` (ou `docker compose -f compose.yaml up`).

1) Se você recebeu "'podman' não é reconhecido" (Windows)

- Recomendado: instalar Podman Desktop: https://podman-desktop.io/
- Alternativa (WSL2): instalar Podman dentro da sua distro (apt/pacman) e usar o terminal da distro.
- Se preferir não instalar Podman, pode usar Docker Desktop e os comandos Docker abaixo.

2) (Opcional) instalar `podman-compose`

Se precisar do `podman-compose` (caso o Podman não forneça suporte compose direto):

```bash
python -m pip install --user podman-compose
```

3) Comandos Podman (construir e testar isolado)

```bash
cd projeto-cos/ms-disciplina
podman build -t ms-disciplina:1.0 .
podman run --rm -p 8081:8081 ms-disciplina:1.0

# em outro terminal
curl http://localhost:8081/disciplinas
```

```bash
cd projeto-cos/ms-tarefa
podman build -t ms-tarefa:1.0 .
podman run --rm -p 8082:8082 --env URL_DISC=http://localhost:8081/disciplinas/ ms-tarefa:1.0

# em outro terminal
curl http://localhost:8082/tarefas
```

4) Subir integrado com podman-compose

```bash
cd projeto-cos
podman-compose up
```

5) Alternativa usando Docker (se você não quiser instalar Podman)

```bash
cd projeto-cos
docker build -t ms-disciplina:1.0 ms-disciplina
docker build -t ms-tarefa:1.0 ms-tarefa

# rodar isolado (exemplo)
docker run --rm -p 8081:8081 ms-disciplina:1.0
docker run --rm -p 8082:8082 --env URL_DISC=http://localhost:8081/disciplinas/ ms-tarefa:1.0

# ou usar compose (nome do arquivo: compose.yaml)
docker compose -f compose.yaml up
```

6) Observações sobre ms-tarefa

Edite o código do `ms-tarefa` para usar a variável de ambiente `URL_DISC`, por exemplo:

```java
@Value("${URL_DISC:http://localhost:8081/disciplinas/}")
private String urlDisciplina;
```

7) Publicar no GitHub

```bash
git add .
git commit -m "Add Dockerfiles and compose for projeto-cos"
git push origin main
```

Arquivo(s) relevantes:

- `projeto-cos/ms-disciplina/Dockerfile`
- `projeto-cos/ms-tarefa/Dockerfile`
- `projeto-cos/compose.yaml`

Se quiser, eu posso:
- Comitar essas mudanças e criar o commit local. 
- Fazer o push para o GitHub (preciso que confirme que você quer que eu faça e que suas credenciais/git remotes estejam configurados).

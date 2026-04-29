### Nome: Ali Andrea 
### RM: 558052
# Meeting Room API
API REST para gerenciamento de salas de reunião e reservas, desenvolvida com Java 17 e Spring Boot 3.

---
## Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade |
|---|---|---|
| Java | 21+ | Linguagem principal |
| Spring Boot | 4.0.6 | Framework base |
| Spring Security | 6.x | Autenticação e autorização |
| H2 Database | Runtime | Banco de dados em memória |
| Lombok | - | Redução de boilerplate |

## Como Executar

### Pré-requisitos
- Java 21+
- Maven 3.8+

### Executando a aplicação

```bash
# Clonar o repositório
git clone https://github.com/seu-usuario/meeting-room-api.git
cd meeting-room-api

# Compilar e executar
Ir no arquivo MeetingRoomApplication é apertar no botão de executar ▶️
```

A aplicação estará disponível em: **http://localhost:8080**

### Salas de Reunião

| Método | Endpoint | Descrição | Auth |
|---|---|---|---|
| GET | `/api/salas` | Listar salas |
| GET | `/api/salas/{id}` | Buscar sala por ID |
| POST | `/api/salas` | Criar sala |
| PUT | `/api/salas/{id}` | Atualizar sala | 
| DELETE | `/api/salas/{id}` | Remover sala | 

**Parâmetros de filtro para GET /api/salas:**
- `nome` - filtro parcial por nome
- `localizacao` - filtro parcial por localização
- `capacidade` - filtro parcial por capacidade

### Reservas

| Método | Endpoint | Descrição | Auth |
|---|---|---|---|
| GET | `/api/reservas` | Listar reservas (paginado + filtros) |
| GET | `/api/reservas/{id}` | Buscar reserva por ID |
| POST | `/api/reservas` | Criar reserva |
| DELETE | `/api/reservas/{id}` | Cancelar reserva |

**Parâmetros de filtro para GET /api/reservas:**
- `salaId` - ID da sala
- `responsavel` - filtro parcial por nome do responsável
- `dataHoraInicio` - data/hora de início
- `dataHoraFim` - data/hora de fim 

## Console H2

Acesse o banco de dados em memória:

```
http://localhost:8080/h2-console
```

Configurações de conexão:
- **JDBC URL:** `jdbc:h2:mem:meetingroom`
- **Username:** `sa`
- **Password:** (deixar em branco)

## Exemplos de Uso:
Estão dentro do arquivo requisicoes_insomnia.txt

# Funcionamento requisição Controller

1. Controller recebe o JSON.
2. Spring converte JSON em TaskRequestDTO.
3. Service recebe o DTO.
4. Mapper converte DTO em Entity.
5. Repository persiste no PostgreSQL.
6. Mapper converte Entity salva em ResponseDTO.
7. Controller retorna HTTP 201 Created.
create table clientes (
    id uuid primary key,
    nome varchar(255) not null,
    email varchar(255) not null unique,
    cpf varchar(14) not null unique,
    data_hora_cadastro timestamp not null,
    data_hora_atualizacao timestamp null
)
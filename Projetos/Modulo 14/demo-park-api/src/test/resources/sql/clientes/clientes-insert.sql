insert into USUARIOS (id, username, password, role) values (100, 'ana@email.com', '$2a$12$FU9UtzP9tjLZr7IUAg9Uj.t2AyZ4hhx/Yiy6.pyIqN7H92RXafnBO', 'ROLE_ADMIN');
insert into USUARIOS (id, username, password, role) values (101, 'bia@email.com', '$2a$12$FU9UtzP9tjLZr7IUAg9Uj.t2AyZ4hhx/Yiy6.pyIqN7H92RXafnBO', 'ROLE_CLIENTE');
insert into USUARIOS (id, username, password, role) values (102, 'bob@email.com', '$2a$12$FU9UtzP9tjLZr7IUAg9Uj.t2AyZ4hhx/Yiy6.pyIqN7H92RXafnBO', 'ROLE_CLIENTE');
insert into USUARIOS (id, username, password, role) values (103, 'tody@email.com', '$2a$12$FU9UtzP9tjLZr7IUAg9Uj.t2AyZ4hhx/Yiy6.pyIqN7H92RXafnBO', 'ROLE_CLIENTE');

insert into CLIENTES (id, nome, cpf, id_usuario) values (10, 'Bianca Silva', '94393122038', 101);
insert into CLIENTES (id, nome, cpf, id_usuario) values (20, 'Roberto Gomes', '89406339030', 102);
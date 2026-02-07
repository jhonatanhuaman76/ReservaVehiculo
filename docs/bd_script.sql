-- EJECUTAR ANTES DE CORRER EL BACKEND
create database reserva_vehiculo_bd;

-- EJECUTAR DESPUES DE CORRER EL BACKEND
use ciber_rent;
insert into users(username, password, full_name)
values
    ('recep', '$2a$12$BwRECNxxP9aK.omjVW/lP.50jSPyjg5BROz9UaRHv4E2UFWQBgble', 'Jhonatan Huaman');

insert into roles(name)
values
    ('ADMIN'),
    ('RECEPCIONISTA');

insert into user_roles (user_id, role_id)
values
    (1, 1);
-- EJECUTAR ANTES DE CORRER EL BACKEND
create database reserva_vehiculo_bd;

-- EJECUTAR DESPUES DE CORRER EL BACKEND
use reserva_vehiculo_bd;
insert into users(username, password, full_name)
values
    ('recep', '$2a$12$wHcdRXYDNixqNqKplwLeRuRKuEBi7/.nmqW1YOplmkWK.vM0iiuDi', 'Jhonatan Huaman');

insert into roles(name)
values
    ('ADMIN'),
    ('RECEPCIONISTA');

insert into user_roles (user_id, role_id)
values
    (1, 1);
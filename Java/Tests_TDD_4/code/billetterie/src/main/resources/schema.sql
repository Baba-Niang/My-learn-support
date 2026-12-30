create table tickets (
    id        bigint auto_increment primary key,
    telephone varchar(20) not null,
    zone      int         not null,
    prix      int         not null,
    achat     timestamp   not null
);

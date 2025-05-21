--liquibase formatted sql
--changeset d.novikov:init

--Таблица статусов
CREATE TABLE statuses(
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    date TIMESTAMP NOT NULL,
    text VARCHAR(255),
    user_id UUID,
    module_id UUID,
    FOREIGN KEY (module_id) REFERENCES modules(id)
);
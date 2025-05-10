--liquibase formatted sql
--changeset an.bogdanov:init

-- Таблица модулей
CREATE TABLE modules (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    position INT NOT NULL DEFAULT 0
);

-- Таблица глав
CREATE TABLE chapters (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    position INT NOT NULL DEFAULT 0,
    module_id UUID NOT NULL,
    FOREIGN KEY (module_id) REFERENCES modules(id) ON DELETE CASCADE
);

-- Таблица подглав
CREATE TABLE subchapters (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    title VARCHAR(255),
    position INT NOT NULL DEFAULT 0,
    chapter_id UUID,
    FOREIGN KEY (chapter_id) REFERENCES chapters(id) ON DELETE CASCADE
);

-- Таблица уроков
CREATE TABLE lessons (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    title VARCHAR(255),
    position INT NOT NULL DEFAULT 0,
    type VARCHAR(63),
    content VARCHAR(1024),
    subchapter_id UUID,
    FOREIGN KEY (subchapter_id) REFERENCES subchapters(id) ON DELETE CASCADE
);

-- Таблица прогресса пользователей по модулю
CREATE TABLE user_progress (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    user_id VARCHAR(255),
    module_id UUID,
    current_lesson_id UUID,
    FOREIGN KEY (module_id) REFERENCES modules(id),
    FOREIGN KEY (current_lesson_id) REFERENCES lessons(id)
);

-- Таблица прогресса пользователей по модулю
CREATE TABLE lesson_progress (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    user_id VARCHAR(255),
    module_id UUID,
    lesson_id UUID,
    completed_at TIMESTAMP WITHOUT TIME ZONE DEFAULT now(),
    FOREIGN KEY (module_id) REFERENCES modules(id),
    FOREIGN KEY (lesson_id) REFERENCES lessons(id)
);

--Таблица статусов
CREATE TABLE statuses(
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    date DATE NOT NULL,
    text VARCHAR(255),
    user_id UUID,
    FOREIGN KEY (module_id) REFERENCES modules(id)
);
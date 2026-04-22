CREATE TABLE IF NOT EXISTS user_buyer (
    id BIGSERIAL PRIMARY KEY,
    user_name VARCHAR(100) NOT NULL,
    user_email VARCHAR(150) NOT NULL UNIQUE,
    user_tel VARCHAR(50) NOT NULL,
    user_city VARCHAR(100) NOT NULL,
    user_work VARCHAR(150) NOT NULL
);

CREATE TABLE IF NOT EXISTS user_seller (
    id BIGSERIAL PRIMARY KEY,
    user_name VARCHAR(100) NOT NULL,
    user_email VARCHAR(150) NOT NULL UNIQUE,
    user_tel VARCHAR(50) NOT NULL,
    user_company VARCHAR(150) NOT NULL,
    user_password VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS product (
    id BIGSERIAL PRIMARY KEY,
    product_title VARCHAR(150) NOT NULL,
    product_price NUMERIC(12, 2) NOT NULL,
    product_coin VARCHAR(20) NOT NULL,
    product_outor VARCHAR(150) NOT NULL,
    product_category VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS cart (
    id BIGSERIAL PRIMARY KEY,
    cart_title VARCHAR(150) NOT NULL,
    cart_customer VARCHAR(150) NOT NULL,
    cart_count INT NOT NULL,
    cart_price NUMERIC(12, 2) NOT NULL
);

CREATE TABLE IF NOT EXISTS chat (
    id BIGSERIAL PRIMARY KEY,
    chat_sender VARCHAR(150) NOT NULL,
    chat_receiver VARCHAR(150) NOT NULL,
    chat_message TEXT NOT NULL,
    chat_time TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS profile (
    id BIGSERIAL PRIMARY KEY,
    profile_name VARCHAR(120) NOT NULL,
    profile_email VARCHAR(150) NOT NULL UNIQUE,
    profile_tel VARCHAR(50) NOT NULL,
    profile_city VARCHAR(100) NOT NULL,
    profile_about TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS coment (
    id BIGSERIAL PRIMARY KEY,
    coment_author VARCHAR(150) NOT NULL,
    coment_text TEXT NOT NULL,
    coment_time TIMESTAMP NOT NULL
);

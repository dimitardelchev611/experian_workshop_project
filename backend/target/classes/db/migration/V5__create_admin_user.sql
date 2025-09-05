INSERT INTO customer (full_name, email, password, roles, balance)
VALUES (
    'Bank Admin',
    'admin@bank.com',
    '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36B1kJHJWJl8fpl3KQ5Kz0K', -- "admin123" hashed
    'ROLE_ADMIN',
    0.00
);

CREATE TABLE IF NOT EXISTS person (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100)
);

INSERT INTO person (id, name, email)
VALUES ('Alice', 'alice@test.com'),
       ('Bob', 'bob@test.com');


-- podman compose --file docker-compose.yml up --detach
--podman machine start
--podman machine stop
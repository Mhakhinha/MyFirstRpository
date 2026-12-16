-- Tablas con el esquema por defecto de Spring Security
CREATE TABLE users (
    username VARCHAR(50)  NOT NULL PRIMARY KEY,
    password VARCHAR(100) NOT NULL,
    enabled  BOOLEAN      NOT NULL
);

CREATE TABLE authorities (
    username  VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    CONSTRAINT fk_authorities_users FOREIGN KEY (username) REFERENCES users (username),
    UNIQUE KEY ix_auth_username (username, authority)
);

-- Contraseñas cifradas con BCrypt se ha usado una clase integrada de Spring Security que me permite cifrar las contraseñas:
--   admin / admin1234,  usuario / user1234,  usuarioPrueba / prueba1234
-- la clase para cifrar las contraseñas seria algo así:
-- public class GeneradorHash {
--      public static void main(String[] args) {
--          BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
--          System.out.println(encoder.encode("la_contraseña_que_quieras_cifrar"));
--      }
INSERT INTO users (username, password, enabled) VALUES
    ('admin',         '$2a$10$bIFZY1/JqSLHBmvARtFuUukx2GARRHgEmoxL22aFgVY5Yvx9R..gW', TRUE),
    ('usuario',       '$2a$10$fC.RHH5Tc6o2axgvv8N5yu/xWp7X.T/xgK34Ci8r/3Ud1UyVS8dT6', TRUE),
    ('usuarioPrueba', '$2a$10$U4KRqzCHBU4PZ8xwupBLsu/5Sq13/8PTBGsYIdLotghIMbPz60DGq', TRUE);

INSERT INTO authorities (username, authority) VALUES
    ('admin',         'ROLE_ADMIN'),
    ('usuario',       'ROLE_USER'),
    ('usuarioPrueba', 'ROLE_USER');
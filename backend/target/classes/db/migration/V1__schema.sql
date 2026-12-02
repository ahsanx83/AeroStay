CREATE TABLE users (
  id            CHAR(36)     PRIMARY KEY,
  full_name     VARCHAR(100) NOT NULL,
  email         VARCHAR(150) NOT NULL UNIQUE,
  password_hash VARCHAR(100) NOT NULL,
  role          VARCHAR(20)  NOT NULL,
  created_at    DATETIME     NOT NULL
);

CREATE TABLE rooms (
  id              CHAR(36)      PRIMARY KEY,
  hotel_name      VARCHAR(150)  NOT NULL,
  city            VARCHAR(100)  NOT NULL,
  room_type       VARCHAR(50)   NOT NULL,
  price_per_night DECIMAL(10,2) NOT NULL,
  total_rooms     INT           NOT NULL,
  available_rooms INT           NOT NULL,
  version         BIGINT        NOT NULL DEFAULT 0
);

CREATE TABLE bookings (
  id              CHAR(36)      PRIMARY KEY,
  reference       VARCHAR(10)   NOT NULL UNIQUE,
  user_id         CHAR(36)      NULL,
  room_id         CHAR(36)      NOT NULL,
  guest_name      VARCHAR(100)  NOT NULL,
  guest_email     VARCHAR(150)  NOT NULL,
  check_in        DATE          NOT NULL,
  check_out       DATE          NOT NULL,
  nights          INT           NOT NULL,
  total_price     DECIMAL(10,2) NOT NULL,
  status          VARCHAR(20)   NOT NULL,
  idempotency_key VARCHAR(100)  NULL,
  hold_expires_at DATETIME      NULL,
  created_at      DATETIME      NOT NULL,
  confirmed_at    DATETIME      NULL,
  CONSTRAINT fk_bookings_room FOREIGN KEY (room_id) REFERENCES rooms(id),
  INDEX idx_bookings_idempotency (idempotency_key),
  INDEX idx_bookings_user (user_id)
);

CREATE TABLE refresh_tokens (
  id         CHAR(36)     PRIMARY KEY,
  user_id    CHAR(36)     NOT NULL,
  token      VARCHAR(200) NOT NULL UNIQUE,
  expires_at DATETIME     NOT NULL,
  revoked    BOOLEAN      NOT NULL DEFAULT FALSE,
  CONSTRAINT fk_refresh_user FOREIGN KEY (user_id) REFERENCES users(id)
);

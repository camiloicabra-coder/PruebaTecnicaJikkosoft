
CREATE DATABASE IF NOT EXISTS biblioteca_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE biblioteca_db;


CREATE TABLE IF NOT EXISTS library_branch (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  address VARCHAR(500),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- Tabla: Miembros
CREATE TABLE IF NOT EXISTS member (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  full_name VARCHAR(255) NOT NULL,
  email VARCHAR(255) UNIQUE,
  phone VARCHAR(50),
  member_since DATE DEFAULT (CURRENT_DATE),
  active TINYINT(1) DEFAULT 1,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- Tabla: Libros
CREATE TABLE IF NOT EXISTS book (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(500) NOT NULL,
  author VARCHAR(255),
  isbn VARCHAR(20) UNIQUE,
  published_year SMALLINT,
  total_copies INT UNSIGNED DEFAULT 1,
  available_copies INT UNSIGNED DEFAULT 1,
  library_id BIGINT UNSIGNED,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_book_library FOREIGN KEY (library_id) REFERENCES library_branch(id) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Tabla: Préstamos
CREATE TABLE IF NOT EXISTS loan (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  book_id BIGINT UNSIGNED NOT NULL,
  member_id BIGINT UNSIGNED NOT NULL,
  loan_date DATE DEFAULT (CURRENT_DATE),
  due_date DATE,
  return_date DATE,
  status ENUM('ACTIVE','RETURNED','OVERDUE') DEFAULT 'ACTIVE',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_loan_book FOREIGN KEY (book_id) REFERENCES book(id) ON DELETE CASCADE,
  CONSTRAINT fk_loan_member FOREIGN KEY (member_id) REFERENCES member(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Triggers: control de copias disponibles
DELIMITER //


CREATE TRIGGER trg_before_insert_loan
BEFORE INSERT ON loan
FOR EACH ROW
BEGIN
  DECLARE avail INT;
  SELECT available_copies INTO avail FROM book WHERE id = NEW.book_id FOR UPDATE;
  IF avail IS NULL THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Libro no encontrado';
  END IF;
  IF avail <= 0 THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'No hay copias disponibles para este libro';
  END IF;
  UPDATE book SET available_copies = available_copies - 1 WHERE id = NEW.book_id;
END
//


CREATE TRIGGER trg_after_update_loan
AFTER UPDATE ON loan
FOR EACH ROW
BEGIN
  IF OLD.return_date IS NULL AND NEW.return_date IS NOT NULL THEN
    UPDATE book SET available_copies = available_copies + 1 WHERE id = NEW.book_id;
  END IF;
END
//

DELIMITER ;

-- Datos de ejemplo
INSERT INTO library_branch (name, address) VALUES ('Sede Central', 'Calle 1 #1-01'), ('Sede Norte', 'Calle 2 #2-02');

INSERT INTO book (title, author, isbn, published_year, total_copies, available_copies, library_id) VALUES
('Clean Code', 'Robert C. Martin', '9780132350884', 2008, 3, 3, 1),
('Effective Java', 'Joshua Bloch', '9780134685991', 2018, 2, 2, 1),
('Java: A Beginner''s Guide', 'Herbert Schildt', '9781260440218', 2019, 1, 1, 2);

INSERT INTO member (full_name, email, phone) VALUES ('Juan Perez', 'juan@example.com', '3001234567'), ('Ana Gomez', 'ana@example.com', '3107654321');


CREATE TABLE IF NOT EXISTS employee (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL,
  age VARCHAR(3) NOT NULL
);

INSERT INTO employee (name, email, age) VALUES
('Amiya', 'ar@gmail', '25')
ON DUPLICATE KEY UPDATE name = VALUES(name);

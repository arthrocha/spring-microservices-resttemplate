CREATE TABLE IF NOT EXISTS employee (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL,
  age VARCHAR(3) NOT NULL
);

CREATE TABLE IF NOT EXISTS address (
  id INT PRIMARY KEY AUTO_INCREMENT,
  city VARCHAR(100) NOT NULL,
  state VARCHAR(100) NOT NULL,
  employee_id INT NOT NULL,
  CONSTRAINT fk_address_employee
    FOREIGN KEY (employee_id) REFERENCES employee(id)
);

INSERT INTO employee (name, email, age) VALUES
('Amiya', 'ar@gmail', '25'),
('Asish', 'asis@gmail', '30');

INSERT INTO address (city, state, employee_id) VALUES
('BLS', 'Odisha', 2);

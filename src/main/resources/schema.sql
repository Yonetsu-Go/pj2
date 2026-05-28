-- 仕入
CREATE TABLE buy (
    id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price1 INT NOT NULL,
    unit_price2 INT NOT NULL,
    buy_date DATE
);

-- 売上
CREATE TABLE sale (
    id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    sale_date DATE
);


CREATE TABLE product (
    id INT PRIMARY KEY,
    name VARCHAR(50)
);


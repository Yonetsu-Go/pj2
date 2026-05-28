
-- 仕入データ
INSERT INTO buy (product_id, quantity, unit_price1,unit_price2, buy_date) VALUES
(1, 100, 100, 500, '2026-05-01');


-- 売上データ
INSERT INTO sale (product_id, quantity, sale_date) VALUES
(1, 50,'2026-05-01');


-- 商品マスタ（追加）
INSERT INTO product (id, name) VALUES
(1, 'マグロ'),
(2, 'サーモン'),
(3, 'タイ'),
(4, 'アジ'),
(5, 'サバ');

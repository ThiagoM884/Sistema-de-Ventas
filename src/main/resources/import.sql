-- =====================
-- PRODUCTOS
-- =====================
INSERT INTO PRODUCTOS ( nombre_producto, precio, stock) VALUES ( 'Buscapina DUO', 3500, 50);
INSERT INTO PRODUCTOS ( nombre_producto, precio, stock) VALUES ( 'Tafirol 1g', 5700, 30);
INSERT INTO PRODUCTOS ( nombre_producto, precio, stock) VALUES ( 'Ibuprofeno 600', 4200, 20);
INSERT INTO PRODUCTOS ( nombre_producto, precio, stock) VALUES ('Paracetamol 500', 2500, 10);

-- =====================
-- VENTAS
-- =====================
INSERT INTO VENTAS ( fecha_pedido, total) VALUES ( '2026-04-25', 0);
INSERT INTO VENTAS ( fecha_pedido, total) VALUES ('2026-04-26', 0);
INSERT INTO VENTAS ( fecha_pedido, total) VALUES ('2026-04-27', 0);
INSERT INTO VENTAS ( fecha_pedido, total) VALUES ( '2026-04-29', 0);

-- =====================
-- DETALLE VENTA
-- (id, cantidad, precio_unitario, producto_id, venta_id)
-- =====================

-- Venta 1
INSERT INTO DETALLE_VENTA (cantidad, precio_unitario, id_producto, id_venta) VALUES ( 3, 3500, 1, 1);
INSERT INTO DETALLE_VENTA  (cantidad, precio_unitario, id_producto, id_venta) VALUES ( 2, 5700, 2, 1);

-- Venta 2
INSERT INTO DETALLE_VENTA (cantidad, precio_unitario, id_producto, id_venta) VALUES ( 5, 4200, 3, 2);
INSERT INTO DETALLE_VENTA (cantidad, precio_unitario, id_producto, id_venta) VALUES ( 1, 2500, 4, 2);

-- Venta 3
INSERT INTO DETALLE_VENTA (cantidad, precio_unitario, id_producto, id_venta) VALUES ( 4, 3500, 1, 3);
INSERT INTO DETALLE_VENTA (cantidad, precio_unitario, id_producto, id_venta) VALUES ( 2, 5700, 2, 3);

-- Venta 4
INSERT INTO DETALLE_VENTA (cantidad, precio_unitario, id_producto, id_venta) VALUES ( 6, 3500, 1, 4);
INSERT INTO DETALLE_VENTA (cantidad, precio_unitario, id_producto, id_venta) VALUES ( 3, 4200, 3, 4);
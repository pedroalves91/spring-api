CREATE TABLE cart_items
(
    id         BIGINT NOT NULL AUTO_INCREMENT,
    quantity   INT    NOT NULL,
    product_id BIGINT NOT NULL,
    cart_id    VARCHAR(36) NOT NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

ALTER TABLE cart_items
    ADD CONSTRAINT fk_cart_items_product FOREIGN KEY (product_id) REFERENCES products (id) ON DELETE CASCADE;

ALTER TABLE cart_items
    ADD CONSTRAINT fk_cart_items_cart FOREIGN KEY (cart_id) REFERENCES carts (id) ON DELETE CASCADE;

CREATE INDEX fk_cart_items_product ON cart_items (product_id);

CREATE INDEX fk_cart_items_cart ON cart_items (cart_id);


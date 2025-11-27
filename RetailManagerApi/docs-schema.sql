CREATE TABLE stores (
    store_id SERIAL PRIMARY KEY,
    store_name VARCHAR(120),
    location VARCHAR(200),
    contact VARCHAR(40),
    store_code VARCHAR(60) UNIQUE NOT NULL
);

CREATE TABLE items (
    item_id SERIAL PRIMARY KEY,
    item_name VARCHAR(120),
    item_type VARCHAR(100),
    unit_price NUMERIC(10,2),
    sku VARCHAR(120) UNIQUE NOT NULL
);

CREATE TABLE transactions (
    transaction_id SERIAL PRIMARY KEY,
    registered_at TIMESTAMP,
    store_id INTEGER REFERENCES stores(store_id),
    grand_total NUMERIC(10,2)
);

CREATE TABLE transaction_details (
    transaction_id INTEGER REFERENCES transactions(transaction_id),
    item_id INTEGER REFERENCES items(item_id),
    quantity INTEGER,
    price_each NUMERIC(10,2),
    line_total NUMERIC(10,2),
    PRIMARY KEY (transaction_id, item_id)
);

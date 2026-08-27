INSERT INTO customers (id, name) VALUES
    (1, 'Alice Johnson');

INSERT INTO customers (id, name) VALUES
    (2, 'Bob Smith');

INSERT INTO customers (id, name) VALUES
    (3, 'Charlie Brown');

INSERT INTO customers (id, name) VALUES
    (4, 'Diana Wilson');


INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (1, 120.00, '2026-01-10', 1);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (2, 75.00, '2026-01-20', 1);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (3, 150.00, '2026-02-05', 1);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (4, 45.00, '2026-02-15', 1);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (5, 200.00, '2026-03-10', 1);


INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (6, 100.00, '2026-01-12', 2);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (7, 60.00, '2026-01-25', 2);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (8, 125.00, '2026-02-08', 2);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (9, 80.00, '2026-03-03', 2);


INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (10, 50.00, '2026-01-05', 3);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (11, 101.00, '2026-02-14', 3);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (12, 300.00, '2026-03-20', 3);


INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (13, 40.00, '2026-01-07', 4);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (14, 55.00, '2026-02-17', 4);

INSERT INTO customer_transactions
    (id, amount, transaction_date, customer_id)
VALUES
    (15, 175.00, '2026-03-22', 4);
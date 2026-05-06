-- Insert sample data into CashCard table
INSERT INTO cash_card (id, owner_name, balance, created_at) VALUES
(101, 'Pardhu', 1000.0, CURRENT_TIMESTAMP),
(102, 'Ravi', 2000.0, CURRENT_TIMESTAMP);

-- Insert sample data into Transaction table
INSERT INTO transactions (id, amount, type, timestamp, cashcard_id) VALUES
(101, 500.0, 'DEPOSIT', CURRENT_TIMESTAMP, 101),
(102, 200.0, 'WITHDRAW', CURRENT_TIMESTAMP, 101),
(103, 1000.0, 'DEPOSIT', CURRENT_TIMESTAMP, 102);
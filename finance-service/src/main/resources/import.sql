
INSERT INTO payment_methods (method_name, is_active) VALUES ('Credit Card', TRUE);
INSERT INTO payment_methods (method_name, is_active) VALUES ('Debit Card', TRUE);
INSERT INTO payment_methods (method_name, is_active) VALUES ('Cash', TRUE);
INSERT INTO payment_methods (method_name, is_active) VALUES ('Bank Transfer', TRUE);
INSERT INTO payment_methods (method_name, is_active) VALUES ('PayPal', TRUE);
INSERT INTO payment_methods (method_name, is_active) VALUES ('Crypto', FALSE);

INSERT INTO tax_rates (tax_name, percentage) VALUES ('STANDARD_VAT_20', 20.00);
INSERT INTO tax_rates (tax_name, percentage) VALUES ('ECO_FRIENDLY_VAT_8', 8.00);
INSERT INTO tax_rates (tax_name, percentage) VALUES ('TOURISM_TAX_15', 15.00);

INSERT INTO invoices (booking_id, tax_rate_id, subtotal, total_amount, status, due_date, created_at, company_name, tax_id) VALUES (1, 1, 500.00, 540.00, 'PAID', '2025-06-15', '2025-06-01', NULL, NULL);
INSERT INTO invoices (booking_id, tax_rate_id, subtotal, total_amount, status, due_date, created_at, company_name, tax_id) VALUES (2, 1, 350.00, 402.50, 'PENDING', '2025-06-25', '2025-06-10', NULL, NULL);
INSERT INTO invoices (booking_id, tax_rate_id, subtotal, total_amount, status, due_date, created_at, company_name, tax_id) VALUES (3, 2, 750.00, 810.00, 'PAID', '2025-07-15', '2025-07-01', 'Tech Corp d.o.o.', '123456789');
INSERT INTO invoices (booking_id, tax_rate_id, subtotal, total_amount, status, due_date, created_at, company_name, tax_id) VALUES (4, 1, 600.00, 690.00, 'PENDING', '2025-07-30', '2025-07-15', 'Global Solutions d.o.o.', '987654321');
INSERT INTO invoices (booking_id, tax_rate_id, subtotal, total_amount, status, due_date, created_at, company_name, tax_id) VALUES (5, 3, 400.00, 420.00, 'PENDING', '2025-08-10', '2025-08-01', NULL, NULL);

INSERT INTO transactions (invoice_id, payment_method_id, amount, transaction_date) VALUES (1, 1, 600.00, '2025-06-02 14:30:00');
INSERT INTO transactions (invoice_id, payment_method_id, amount, transaction_date) VALUES (3, 4, 825.00, '2025-07-02 10:15:00');
INSERT INTO transactions (invoice_id, payment_method_id, amount, transaction_date) VALUES (2, 5, 200.00, '2025-06-12 16:45:00');

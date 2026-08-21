INSERT INTO pickup_requests (customer_id, address_id, branch_id, scheduled_date, time_window, package_count,
                             estimated_weight_grams, status, notes, collected_at, created_at, updated_at)
VALUES (1, 1, 1, CURRENT_DATE + 1, '08:00-12:00', 2, 1200, 'SCHEDULED',
        'Coleta de documentos e pequena encomenda.', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO delivery_attempts (shipment_id, attempt_number, outcome, occurred_at, recipient_name, observations,
                               created_at, updated_at)
VALUES (1, 1, 'RECIPIENT_ABSENT', CURRENT_TIMESTAMP, NULL,
        'Tentativa registrada para demonstração; objeto segue em trânsito.', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
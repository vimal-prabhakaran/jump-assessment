CREATE TABLE conversion_history (
    id BIGSERIAL PRIMARY KEY ,
    usd_amount DECIMAL(15,2),
    target_currency VARCHAR(10),
    converted_amount DECIMAL(15,2),
    exchange_rate DECIMAL(15,6),
    conversion_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
)
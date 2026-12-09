CREATE TABLE business_profile (
    seller_id VARCHAR(50) PRIMARY KEY,
    business_name VARCHAR(150) NOT NULL,
    registration_no VARCHAR(60),
    branch_name VARCHAR(120),
    address VARCHAR(255),
    sst_registration_id VARCHAR(60),
    beneficiary_name VARCHAR(150),
    bank_name VARCHAR(100),
    bank_account_no VARCHAR(60),
    swift_code VARCHAR(20)
);

CREATE TABLE customer (
    customer_id VARCHAR(50) PRIMARY KEY,
    customer_name VARCHAR(150) NOT NULL,
    billing_address VARCHAR(255),
    phone_no VARCHAR(40),
    primary_email VARCHAR(150),
    suppress_reminders BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE tax_policy (
    tax_policy_id VARCHAR(50) PRIMARY KEY,
    seller_id VARCHAR(50) NOT NULL,
    tax_code VARCHAR(30) NOT NULL,
    tax_name VARCHAR(100) NOT NULL,
    tax_rate DECIMAL(6, 4) NOT NULL DEFAULT 0.0000,
    is_inclusive BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_tax_policy_seller
        FOREIGN KEY (seller_id) REFERENCES business_profile (seller_id)
);

CREATE TABLE policy (
    policy_id VARCHAR(50) PRIMARY KEY,
    seller_id VARCHAR(50) NOT NULL,
    payment_terms VARCHAR(100) NOT NULL,
    grace_period_days INT NOT NULL DEFAULT 0,
    terms_and_conditions TEXT,
    disclaimer_url VARCHAR(255),
    CONSTRAINT fk_policy_seller
        FOREIGN KEY (seller_id) REFERENCES business_profile (seller_id)
);

CREATE TABLE item (
    item_id VARCHAR(50) PRIMARY KEY,
    sku_code VARCHAR(60) NOT NULL,
    description VARCHAR(255) NOT NULL,
    unit_price DECIMAL(12, 2) NOT NULL,
    tax_policy_id VARCHAR(50) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_item_tax_policy
        FOREIGN KEY (tax_policy_id) REFERENCES tax_policy (tax_policy_id)
);

CREATE TABLE invoice (
    invoice_id VARCHAR(50) PRIMARY KEY,
    ref_no VARCHAR(60) NOT NULL,
    code VARCHAR(60),
    customer_id VARCHAR(50) NOT NULL,
    seller_id VARCHAR(50) NOT NULL,
    policy_id VARCHAR(50) NOT NULL,
    issue_date DATE NOT NULL,
    issue_time TIME NOT NULL,
    due_date DATE NOT NULL,
    payment_mode VARCHAR(50),
    issued_by VARCHAR(100),
    sales_person VARCHAR(100),
    subtotal_excl_tax DECIMAL(12, 2) NOT NULL DEFAULT 0.00,
    total_tax DECIMAL(12, 2) NOT NULL DEFAULT 0.00,
    deposit_amount DECIMAL(12, 2) NOT NULL DEFAULT 0.00,
    total_balance_due DECIMAL(12, 2) NOT NULL DEFAULT 0.00,
    remark VARCHAR(500),
    status VARCHAR(30) NOT NULL DEFAULT 'Draft',
    pdf_file_path VARCHAR(255),
    CONSTRAINT chk_invoice_status
        CHECK (status IN ('Draft', 'Pending Payment', 'Sent', 'Paid', 'Overdue')),
    CONSTRAINT fk_invoice_customer
        FOREIGN KEY (customer_id) REFERENCES customer (customer_id),
    CONSTRAINT fk_invoice_seller
        FOREIGN KEY (seller_id) REFERENCES business_profile (seller_id),
    CONSTRAINT fk_invoice_policy
        FOREIGN KEY (policy_id) REFERENCES policy (policy_id)
);

CREATE TABLE invoice_item (
    invoice_item_id INT AUTO_INCREMENT PRIMARY KEY,
    invoice_id VARCHAR(50) NOT NULL,
    item_id VARCHAR(50) NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    unit_price DECIMAL(12, 2) NOT NULL,
    line_total_excl_tax DECIMAL(12, 2) NOT NULL,
    line_tax_amount DECIMAL(12, 2) NOT NULL,
    line_total_incl_tax DECIMAL(12, 2) NOT NULL,
    CONSTRAINT fk_invoice_item_invoice
        FOREIGN KEY (invoice_id) REFERENCES invoice (invoice_id),
    CONSTRAINT fk_invoice_item_item
        FOREIGN KEY (item_id) REFERENCES item (item_id)
);

CREATE TABLE delivery_log (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    invoice_id VARCHAR(50) NOT NULL,
    recipient_email VARCHAR(150) NOT NULL,
    event_type VARCHAR(50) NOT NULL,
    delivery_status VARCHAR(50) NOT NULL,
    timestamp DATETIME NOT NULL,
    CONSTRAINT fk_delivery_log_invoice
        FOREIGN KEY (invoice_id) REFERENCES invoice (invoice_id)
);
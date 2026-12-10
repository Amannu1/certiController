create table tb_certificate (
    id bigint PRIMARY KEY auto_increment,
    name varchar(100) not null,
    subject varchar(100),
    issuer varchar(100),
    serial_Number varchar(100),
    fingerprint varchar(100),
    valid_from timestamp not null,
    valid_until timestamp not null,
    company_id bigint not null,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_certificate_company
        FOREIGN KEY (company_id)
        REFERENCES tb_company(id)
);

INSERT INTO tb_certificate (
    name,
    subject,
    issuer,
    serial_Number,
    fingerprint,
    valid_from,
    valid_until,
    company_id,
    created_at
) VALUES (
             'Certificado de Teste',
             'CN=Empresa Exemplo LTDA',
             'CN=AC Exemplo',
             '123456789ABC',
             'SHA256:ABCD1234EF567890',
             '2026-01-01 00:00:00',
             '2027-01-01 23:59:59',
             1,
             now()
         );
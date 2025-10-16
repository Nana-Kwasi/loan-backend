-- Insert super admin user
-- Note: Password will be encrypted by Spring Security's BCryptPasswordEncoder

INSERT INTO users (
    username, 
    email, 
    password, 
    first_name, 
    last_name, 
    phone, 
    role, 
    status, 
    branch, 
    must_change_password,
    created_at,
    updated_at
) VALUES (
    'admin',
    'admin@gmail.com',
    '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', -- This is BCrypt hash for 'password123'
    'Nana',
    'Kwasi',
    '0592486117',
    'SYSTEM_ADMIN',
    'ACTIVE',
    'Accra branch',
    false,
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

-- Verify the user was created
SELECT id, username, email, first_name, last_name, role, status, branch 
FROM users 
WHERE username = 'admin';

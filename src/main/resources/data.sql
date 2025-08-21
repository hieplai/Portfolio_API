INSERT INTO users (id, full_name, avatar_url, bio, experience_years, total_projects, email, phone_number, location)
VALUES (1, 'Hiệp Nguyễn', 'https://cdn.com/hiep.jpg', 'Backend Developer', 3, 8, 'hiep@example.com', '0123456789', 'Hà Nội');

INSERT INTO skills (id, name, category, user_id)
VALUES (1, 'Java', 'Backend', 1),
       (2, 'Vue.js', 'Frontend', 1);

INSERT INTO experiences (id, company, location, position, start_date, end_date, description, user_id)
VALUES (1, 'Công ty ABC', 'Hà Nội', 'Backend Dev', '2021-01-01', '2023-06-30', 'Xây dựng REST API cho hệ thống ERP', 1);

INSERT INTO projects (id, title, description, date, thumbnail_url, user_id)
VALUES (1, 'Portfolio Website', 'Website giới thiệu bản thân và dự án.', '2023-10-01', 'https://cdn.com/thumb1.png', 1);

INSERT INTO project_tags (project_id, tags)
VALUES (1, 'Java'),
       (1, 'Spring Boot'),
       (1, 'Portfolio');

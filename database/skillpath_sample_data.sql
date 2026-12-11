-- SkillPath sample catalogue data
-- Run this after the Spring Boot application has created the database tables.
-- The script is safe to run more than once: existing skills, resources and links are skipped.

BEGIN;

-- 1. Sample skills
INSERT INTO skills (skill_name, category, description)
SELECT v.skill_name, v.category, v.description
FROM (VALUES
    ('Java', 'Programming', 'Object-oriented programming language used for software development.'),
    ('Python', 'Programming', 'High-level programming language used for software development, automation and data analysis.'),
    ('SQL', 'Database', 'Writing queries and managing relational databases.'),
    ('PostgreSQL', 'Database', 'Working with PostgreSQL relational database systems.'),
    ('HTML and CSS', 'Web Development', 'Building and styling the structure and presentation of web pages.'),
    ('Spring Boot', 'Web Development', 'Building Java-based web applications and REST services.'),
    ('Computer Networking', 'Networking', 'Understanding network fundamentals, protocols and communication.'),
    ('AWS Cloud', 'Cloud Computing', 'Understanding cloud computing concepts and AWS services.')
) AS v(skill_name, category, description)
WHERE NOT EXISTS (
    SELECT 1 FROM skills s WHERE LOWER(s.skill_name) = LOWER(v.skill_name)
);

-- 2. Sample learning resources
INSERT INTO learning_resources (title, description, resource_url, resource_type)
SELECT v.title, v.description, v.resource_url, v.resource_type
FROM (VALUES
    ('Java Programming Tutorial', 'Learn Java programming fundamentals and object-oriented concepts.', 'https://dev.java/learn/', 'Course'),
    ('Python for Beginners', 'Official Python tutorial and beginner learning material.', 'https://docs.python.org/3/tutorial/', 'Documentation'),
    ('SQL Tutorial', 'Learn SQL concepts and practise writing database queries.', 'https://www.w3schools.com/sql/', 'Tutorial'),
    ('PostgreSQL Documentation', 'Official documentation for PostgreSQL.', 'https://www.postgresql.org/docs/', 'Documentation'),
    ('HTML and CSS Guide', 'Learn the fundamentals of HTML and CSS for building web pages.', 'https://developer.mozilla.org/en-US/docs/Learn', 'Tutorial'),
    ('Spring Boot Guides', 'Guides for building applications with Spring Boot.', 'https://spring.io/guides', 'Documentation'),
    ('Computer Networking Basics', 'Introduction to networking concepts and protocols.', 'https://www.cloudflare.com/learning/network-layer/what-is-a-computer-network/', 'Article'),
    ('AWS Cloud Practitioner', 'Explore the fundamentals of AWS cloud computing.', 'https://skillbuilder.aws/', 'Course')
) AS v(title, description, resource_url, resource_type)
WHERE NOT EXISTS (
    SELECT 1 FROM learning_resources lr WHERE LOWER(lr.title) = LOWER(v.title)
);

-- 3. Link each learning resource to its related skill.
-- ON CONFLICT prevents duplicate links if a relationship already exists.
INSERT INTO skill_resources (resource_id, skill_id)
SELECT lr.id, s.id
FROM (VALUES
    ('Java Programming Tutorial', 'Java'),
    ('Python for Beginners', 'Python'),
    ('SQL Tutorial', 'SQL'),
    ('PostgreSQL Documentation', 'PostgreSQL'),
    ('HTML and CSS Guide', 'HTML and CSS'),
    ('Spring Boot Guides', 'Spring Boot'),
    ('Computer Networking Basics', 'Computer Networking'),
    ('AWS Cloud Practitioner', 'AWS Cloud')
) AS mapping(resource_title, skill_name)
JOIN learning_resources lr ON lr.title = mapping.resource_title
JOIN skills s ON s.skill_name = mapping.skill_name
ON CONFLICT DO NOTHING;

COMMIT;

-- 4. Verify the sample catalogue and relationships
SELECT s.skill_name, lr.title AS learning_resource
FROM skill_resources sr
JOIN skills s ON s.id = sr.skill_id
JOIN learning_resources lr ON lr.id = sr.resource_id
ORDER BY s.skill_name, lr.title;

SELECT * FROM skills;
SELECT * FROM learning_resources;
SELECT * FROM skill_resources;
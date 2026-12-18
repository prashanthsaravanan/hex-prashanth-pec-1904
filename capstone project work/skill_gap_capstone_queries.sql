use skill_gap_db;

-- 1. actors
INSERT INTO actors (actor_name) VALUES ('ADMIN'), ('MANAGER'), ('EMPLOYEE');

-- mysql> select * from actors;
-- +----------+------------+
-- | actor_id | actor_name |
-- +----------+------------+
-- |        1 | ADMIN      |
-- |        3 | EMPLOYEE   |
-- |        2 | MANAGER    |
-- +----------+------------+
-- 3 rows in set (0.00 sec)

-- 2. users (user_id: 1 Anita admin, 2 Priya manager, 3 Arun, 4 Meena, 5 Karthik)
INSERT INTO users (actor_id, full_name, email, password) VALUES
(1, 'Anita Sharma', 'anita@company.com',   'admin123'),
(2, 'Priya Nair',   'priya@company.com',   'manager123'),
(3, 'Arun Kumar',   'arun@company.com',    'emp123'),
(3, 'Meena Iyer',   'meena@company.com',   'emp123'),
(3, 'Karthik Raj',  'karthik@company.com', 'emp123');

-- +---------+----------+--------------+---------------------+------------+
-- | user_id | actor_id | full_name    | email               | password   |
-- +---------+----------+--------------+---------------------+------------+
-- |       1 |        1 | Anita Sharma | anita@company.com   | admin123   |
-- |       2 |        2 | Priya Nair   | priya@company.com   | manager123 |
-- |       3 |        3 | Arun Kumar   | arun@company.com    | emp123     |
-- |       4 |        3 | Meena Iyer   | meena@company.com   | emp123     |
-- |       5 |        3 | Karthik Raj  | karthik@company.com | emp123     |
-- +---------+----------+--------------+---------------------+------------+
-- 5 rows in set (0.00 sec)

-- 3. employees (employee_id: 1 Priya, 2 Arun, 3 Meena, 4 Karthik; admin has no profile)
INSERT INTO employees (user_id, employee_code, department) VALUES
(2, 'E001', 'Engineering'),
(3, 'E002', 'Engineering'),
(4, 'E003', 'Analytics'),
(5, 'E004', 'Engineering');

-- 4. manager_employee (Priya manages Arun, Meena and Karthik)
INSERT INTO manager_employee (manager_id, employee_id) VALUES (1, 2), (1, 3), (1, 4);

-- +------------+-------------+
-- | manager_id | employee_id |
-- +------------+-------------+
-- |          1 |           2 |
-- |          1 |           3 |
-- |          1 |           4 |
-- +------------+-------------+
-- 3 rows in set (0.01 sec)

-- 5. skills and job_roles
INSERT INTO skills (skill_name) VALUES
('Java'), ('SQL'), ('Spring Boot'), ('Python'), ('Communication');

-- +----------+---------------+
-- | skill_id | skill_name    |
-- +----------+---------------+
-- |        5 | Communication |
-- |        1 | Java          |
-- |        4 | Python        |
-- |        3 | Spring Boot   |
-- |        2 | SQL           |
-- +----------+---------------+
-- 5 rows in set (0.00 sec)

INSERT INTO job_roles (role_name) VALUES ('Java Developer'), ('Data Analyst');

-- +-------------+----------------+
-- | job_role_id | role_name      |
-- +-------------+----------------+
-- |           2 | Data Analyst   |
-- |           1 | Java Developer |
-- +-------------+----------------+
-- 2 rows in set (0.01 sec)

-- 6. role_skills (Java Developer: Java 4, SQL 3, Spring Boot 3 | Data Analyst: SQL 4, Python 4, Communication 3)
INSERT INTO role_skills (job_role_id, skill_id, required_level) VALUES
(1, 1, 4), (1, 2, 3), (1, 3, 3),
(2, 2, 4), (2, 4, 4), (2, 5, 3);

-- +-------------+----------+----------------+
-- | job_role_id | skill_id | required_level |
-- +-------------+----------+----------------+
-- |           1 |        1 |              4 |
-- |           1 |        2 |              3 |
-- |           1 |        3 |              3 |
-- |           2 |        2 |              4 |
-- |           2 |        4 |              4 |
-- |           2 |        5 |              3 |
-- +-------------+----------+----------------+
-- 6 rows in set (0.01 sec)

-- 7. courses and course_skills
INSERT INTO courses (course_name, duration_hours, seat_capacity) VALUES
('Advanced Core Java',       40, 3),
('SQL Mastery',              24, 2),
('Spring Boot Fundamentals', 30, 2),
('Python for Data Analysis', 32, 2),
('Business Communication',   16, 5);

-- +-----------+--------------------------+----------------+---------------+
-- | course_id | course_name              | duration_hours | seat_capacity |
-- +-----------+--------------------------+----------------+---------------+
-- |         1 | Advanced Core Java       |             40 |             3 |
-- |         2 | SQL Mastery              |             24 |             2 |
-- |         3 | Spring Boot Fundamentals |             30 |             2 |
-- |         4 | Python for Data Analysis |             32 |             2 |
-- |         5 | Business Communication   |             16 |             5 |
-- +-----------+--------------------------+----------------+---------------+
-- 5 rows in set (0.01 sec)


INSERT INTO course_skills (course_id, skill_id, level_outcome) VALUES
(1, 1, 4), (2, 2, 4), (3, 3, 3), (4, 4, 4), (5, 5, 3);
-- +-----------+----------+---------------+
-- | course_id | skill_id | level_outcome |
-- +-----------+----------+---------------+
-- |         1 |        1 |             4 |
-- |         2 |        2 |             4 |
-- |         3 |        3 |             3 |
-- |         4 |        4 |             4 |
-- |         5 |        5 |             3 |
-- +-----------+----------+---------------+
-- 5 rows in set (0.00 sec)

-- 8. employee_skills (current levels)
INSERT INTO employee_skills (employee_id, skill_id, current_level) VALUES
(2, 1, 2), (2, 2, 2), (2, 3, 1),
(3, 2, 3), (3, 4, 2), (3, 5, 2),
(4, 1, 3);

-- +-------------+----------+---------------+
-- | employee_id | skill_id | current_level |
-- +-------------+----------+---------------+
-- |           2 |        1 |             2 |
-- |           2 |        2 |             2 |
-- |           2 |        3 |             1 |
-- |           3 |        2 |             3 |
-- |           3 |        4 |             2 |
-- |           3 |        5 |             2 |
-- |           4 |        1 |             3 |
-- +-------------+----------+---------------+
-- 7 rows in set (0.00 sec)

-- 9. target_role_assignments (assigned_by = 1, Priya)
INSERT INTO target_role_assignments (employee_id, job_role_id, assigned_by) VALUES
(2, 1, 1),
(3, 2, 1);

-- +-------------+-------------+-------------+--------+
-- | employee_id | job_role_id | assigned_by | status |
-- +-------------+-------------+-------------+--------+
-- |           2 |           1 |           1 | ACTIVE |
-- |           3 |           2 |           1 | ACTIVE |
-- +-------------+-------------+-------------+--------+
-- 2 rows in set (0.00 sec)

-- 10. skill_assignments
INSERT INTO skill_assignments (employee_id, skill_id, assigned_by, target_level) VALUES
(2, 2, 1, 3),
(3, 2, 1, 4);

-- +-------------+----------+-------------+--------------+----------+
-- | employee_id | skill_id | assigned_by | target_level | status   |
-- +-------------+----------+-------------+--------------+----------+
-- |           2 |        2 |           1 |            3 | ASSIGNED |
-- |           3 |        2 |           1 |            4 | ASSIGNED |
-- +-------------+----------+-------------+--------------+----------+
-- 2 rows in set (0.01 sec)

-- 11. course_enrollments (the Java code will create these automatically after a skill assignment)
INSERT INTO course_enrollments (employee_id, course_id, source) VALUES
(2, 2, 'AUTO'),
(3, 2, 'AUTO');

-- +---------------+-------------+-----------+--------+----------+-----------------+
-- | enrollment_id | employee_id | course_id | source | status   | completion_date |
-- +---------------+-------------+-----------+--------+----------+-----------------+
-- |             1 |           2 |         2 | AUTO   | ENROLLED | NULL            |
-- |             2 |           3 |         2 | AUTO   | ENROLLED | NULL            |
-- +---------------+-------------+-----------+--------+----------+-----------------+
-- 2 rows in set (0.01 sec)

-- 1. skills and levels a job role requires
SELECT jr.role_name, s.skill_name, rs.required_level
FROM role_skills rs
JOIN job_roles jr ON jr.job_role_id = rs.job_role_id
JOIN skills s     ON s.skill_id = rs.skill_id
ORDER BY jr.role_name, s.skill_name;

-- +----------------+---------------+----------------+
-- | role_name      | skill_name    | required_level |
-- +----------------+---------------+----------------+
-- | Data Analyst   | Communication |              3 |
-- | Data Analyst   | Python        |              4 |
-- | Data Analyst   | SQL           |              4 |
-- | Java Developer | Java          |              4 |
-- | Java Developer | Spring Boot   |              3 |
-- | Java Developer | SQL           |              3 |
-- +----------------+---------------+----------------+
-- 6 rows in set (0.01 sec)

-- 2. current skill levels of an employee
SELECT u.full_name, s.skill_name, es.current_level
FROM employee_skills es
JOIN employees e ON e.employee_id = es.employee_id
JOIN users u     ON u.user_id = e.user_id
JOIN skills s    ON s.skill_id = es.skill_id
WHERE e.employee_id = 2;

-- +------------+-------------+---------------+
-- | full_name  | skill_name  | current_level |
-- +------------+-------------+---------------+
-- | Arun Kumar | Java        |             2 |
-- | Arun Kumar | SQL         |             2 |
-- | Arun Kumar | Spring Boot |             1 |
-- +------------+-------------+---------------+
-- 3 rows in set (0.01 sec)

-- 3. skill gap between an employee and the active target role
SELECT s.skill_name,
       rs.required_level,
       COALESCE(es.current_level, 0) AS current_level,
       GREATEST(rs.required_level - COALESCE(es.current_level, 0), 0) AS gap
FROM target_role_assignments t
JOIN role_skills rs ON rs.job_role_id = t.job_role_id
JOIN skills s       ON s.skill_id = rs.skill_id
LEFT JOIN employee_skills es
       ON es.employee_id = t.employee_id AND es.skill_id = rs.skill_id
WHERE t.employee_id = 2 AND t.status = 'ACTIVE';

-- +-------------+----------------+---------------+-----+
-- | skill_name  | required_level | current_level | gap |
-- +-------------+----------------+---------------+-----+
-- | Java        |              4 |             2 |   2 |
-- | SQL         |              3 |             2 |   1 |
-- | Spring Boot |              3 |             1 |   2 |
-- +-------------+----------------+---------------+-----+
-- 3 rows in set (0.00 sec)

-- 4. is the employee ready? (number of skills that still have a gap)
SELECT COUNT(*) AS skills_with_gap
FROM target_role_assignments t
JOIN role_skills rs ON rs.job_role_id = t.job_role_id
LEFT JOIN employee_skills es
       ON es.employee_id = t.employee_id AND es.skill_id = rs.skill_id
WHERE t.employee_id = 2 AND t.status = 'ACTIVE'
  AND COALESCE(es.current_level, 0) < rs.required_level;
  
  -- gap occurs in the three skills so, count is 3
--   +-----------------+
-- | skills_with_gap |
-- +-----------------+
-- |               3 |
-- +-----------------+
-- 1 row in set (0.00 sec)

-- 5. courses that can close each gap
SELECT s.skill_name, c.course_id, c.course_name, cs.level_outcome
FROM target_role_assignments t
JOIN role_skills rs   ON rs.job_role_id = t.job_role_id
JOIN skills s         ON s.skill_id = rs.skill_id
JOIN course_skills cs ON cs.skill_id = rs.skill_id AND cs.level_outcome >= rs.required_level
JOIN courses c        ON c.course_id = cs.course_id
LEFT JOIN employee_skills es
       ON es.employee_id = t.employee_id AND es.skill_id = rs.skill_id
WHERE t.employee_id = 2 AND t.status = 'ACTIVE'
AND COALESCE(es.current_level, 0) < rs.required_level;
  
-- +-------------+-----------+--------------------------+---------------+
-- | skill_name  | course_id | course_name              | level_outcome |
-- +-------------+-----------+--------------------------+---------------+
-- | Java        |         1 | Advanced Core Java       |             4 |
-- | SQL         |         2 | SQL Mastery              |             4 |
-- | Spring Boot |         3 | Spring Boot Fundamentals |             3 |
-- +-------------+-----------+--------------------------+---------------+
-- 3 rows in set (0.01 sec)

-- 6. seats used and available for each course
SELECT c.course_name, c.seat_capacity,
       COUNT(ce.enrollment_id) AS seats_taken,
       c.seat_capacity - COUNT(ce.enrollment_id) AS seats_available
FROM courses c
LEFT JOIN course_enrollments ce
       ON ce.course_id = c.course_id AND ce.status IN ('ENROLLED','COMPLETED')
GROUP BY c.course_id, c.course_name, c.seat_capacity;

-- +--------------------------+---------------+-------------+-----------------+
-- | course_name              | seat_capacity | seats_taken | seats_available |
-- +--------------------------+---------------+-------------+-----------------+
-- | Advanced Core Java       |             3 |           0 |               3 |
-- | SQL Mastery              |             2 |           2 |               0 |
-- | Spring Boot Fundamentals |             2 |           0 |               2 |
-- | Python for Data Analysis |             2 |           0 |               2 |
-- | Business Communication   |             5 |           0 |               5 |
-- +--------------------------+---------------+-------------+-----------------+
-- 5 rows in set (0.02 sec)

-- 7. Courses an employee is enrolled in
SELECT c.course_name, ce.source, ce.status
FROM course_enrollments ce
JOIN courses c ON c.course_id = ce.course_id
WHERE ce.employee_id = 2;

-- +-------------+--------+----------+
-- | course_name | source | status   |
-- +-------------+--------+----------+
-- | SQL Mastery | AUTO   | ENROLLED |
-- +-------------+--------+----------+
-- 1 row in set (0.01 sec)

-- 8. who completed which course
SELECT u.full_name, c.course_name, ce.completion_date
FROM course_enrollments ce
JOIN employees e ON e.employee_id = ce.employee_id
JOIN users u     ON u.user_id = e.user_id
JOIN courses c   ON c.course_id = ce.course_id
WHERE ce.status = 'COMPLETED';

-- Empty set (0.01 sec)


DELIMITER $$
CREATE PROCEDURE LOGIN(IN P_full_name varchar(255),IN P_PASSWORD varchar(255),OUT P_ROLE VARCHAR(255))

BEGIN
	declare V_PASSWORD varchar(255);
    declare V_ROLE varchar(255);
    declare V_IS_ACTIVE BOOLEAN;
    
     -- Check whether username exists
    IF NOT EXISTS (
        SELECT 1
        FROM users
        WHERE full_name = p_full_name
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid credentials';
    END IF;
    
    SELECT U.PASSWORD, A.ACTOR_NAME
    INTO V_PASSWORD, V_ROLE
    FROM USERS U
    JOIN ACTORS A ON U.ACTOR_ID = A.ACTOR_ID
    WHERE U.FULL_NAME = P_FULL_NAME;
    
    IF v_password IS NULL OR p_password <> v_password THEN  -- v_password is the DB password, p_password is given by enduser
		SIGNAL sqlstate "45000" SET message_text="Invalid credentials"; -- throw exception
	END IF;
    
    IF v_is_active = FALSE THEN
		SIGNAL sqlstate "45000" SET message_text="User is disabled";
	END IF;
    
    SET p_role = v_role; 

END;
$$

drop procedure login;
CALL LOGIN('Anita Sharma', 'admin123', @role); -- admin
select @role;

-- +-------+
-- | @role |
-- +-------+
-- | ADMIN |
-- +-------+
-- 1 row in set (0.00 sec)

DELIMITER $$

create procedure employee_signup(
IN p_full_name varchar(100),
IN p_email varchar(150),
IN p_password varchar(100),
IN p_department varchar(100)
)
begin
    declare v_actor_id int;
    declare v_user_id int;

    if exists (select 1 from users where email = p_email) then
        signal sqlstate '45000' set message_text = 'Email already registered, try a new one';
    end if;

    select actor_id into v_actor_id from actors where actor_name = 'EMPLOYEE';

    insert into users (actor_id, full_name, email, password)
    values (v_actor_id, p_full_name, p_email, p_password);
    set v_user_id = last_insert_id();

    insert into employees (user_id, employee_code, department)
    values (v_user_id, concat('E', lpad(v_user_id, 3, '0')), p_department);

    select 'Employee signup successful' as message;
end$$

CALL employee_signup('Divya Menon', 'divya@company.com', 'emp1234', 'HR');

DELIMITER $$

create procedure manager_signup(
IN p_full_name varchar(100),
IN p_email varchar(150),
IN p_password varchar(100),
IN p_department varchar(100),
IN p_admin_user_id int
)
begin
    declare v_actor_id int;
    declare v_user_id int;

    if not exists (select 1 from users u join actors a on a.actor_id = u.actor_id
                   where u.user_id = p_admin_user_id and a.actor_name = 'ADMIN') then
        signal sqlstate '45000' set message_text = 'Only an admin can create a manager account';
    end if;

    if exists (select 1 from users where email = p_email) then
        signal sqlstate '45000' set message_text = 'Email already registered, try a new one';
    end if;

    select actor_id into v_actor_id from actors where actor_name = 'MANAGER';

    insert into users (actor_id, full_name, email, password)
    values (v_actor_id, p_full_name, p_email, p_password);
    set v_user_id = last_insert_id();

    insert into employees (user_id, employee_code, department)
    values (v_user_id, concat('E', lpad(v_user_id, 3, '0')), p_department);

    select 'Manager signup successful' as message;
end$$

CALL manager_signup('Ravi Kumar', 'ravi@company.com', 'mgr1234', 'Engineering', 1);

DELIMITER $$

-- Only an admin can create another admin (the very first admin is allowed)
create procedure admin_signup(
IN p_full_name varchar(100),
IN p_email varchar(150),
IN p_password varchar(100),
IN p_admin_user_id int
)
begin
    declare v_actor_id int;

    -- once an admin exists, the person creating the account must be an admin
    if exists (select 1 from users u join actors a on a.actor_id = u.actor_id
               where a.actor_name = 'ADMIN') then
        if not exists (select 1 from users u join actors a on a.actor_id = u.actor_id
                       where u.user_id = p_admin_user_id and a.actor_name = 'ADMIN') then
            signal sqlstate '45000' set message_text = 'Only an admin can create an admin account';
        end if;
    end if;

    if exists (select 1 from users where email = p_email) then
        signal sqlstate '45000' set message_text = 'Email already registered, try a new one';
    end if;

    select actor_id into v_actor_id from actors where actor_name = 'ADMIN';

    -- an admin has no employee profile, so only the users table is filled
    insert into users (actor_id, full_name, email, password)
    values (v_actor_id, p_full_name, p_email, p_password);

    select 'Admin signup successful' as message;
end$$

CALL admin_signup('Sana Ali', 'sana@company.com', 'adm1234', 1); -- successfully admin added

CALL admin_signup('Test', 'test@company.com', 'adm1234', 3); -- Error Code: 1644. Only an admin can create an admin account

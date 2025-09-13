-- INSERT INTO user (id, username, password) VALUES (1, 'alice', 'pass');
-- INSERT INTO problem (id, title, description) VALUES (1, 'Two Sum', 'Find two numbers that add up to target.');
-- INSERT INTO contest (id, name, start_time, end_time) VALUES (1, 'September Challenge', NOW(), NOW() + INTERVAL 7 DAY);

-- Contest
INSERT INTO contest (id, name, start_time, end_time)
VALUES (1, 'Spring Boot Coding Contest', '2025-09-10 10:00:00', '2025-09-10 18:00:00')
ON DUPLICATE KEY UPDATE
  name = VALUES(name),
  start_time = VALUES(start_time),
  end_time = VALUES(end_time);

-- Problems (added expected_output)
INSERT INTO problem (id, contest_id, title, expected_output)
VALUES (1, 1, 'Hello World Problem', 'Hello')
ON DUPLICATE KEY UPDATE
  contest_id = VALUES(contest_id),
  title = VALUES(title),
  expected_output = VALUES(expected_output);

INSERT INTO problem (id, contest_id, title, expected_output)
VALUES (2, 1, 'Sum of Two Numbers', '5') -- Example expected output
ON DUPLICATE KEY UPDATE
  contest_id = VALUES(contest_id),
  title = VALUES(title),
  expected_output = VALUES(expected_output);

-- Users
INSERT INTO users (id, username, email) 
VALUES (1, 'alice', 'alice@example.com')
ON DUPLICATE KEY UPDATE username = VALUES(username), email = VALUES(email);

INSERT INTO users (id, username, email) 
VALUES (2, 'bob', 'bob@example.com')
ON DUPLICATE KEY UPDATE username = VALUES(username), email = VALUES(email);

-- Submissions
-- INSERT INTO submission (id, user_id, problem_id, code, status, submitted_at)
-- VALUES (1, 1, 1, 'System.out.println("Hello")', 'Accepted', NOW())
-- ON DUPLICATE KEY UPDATE
--   user_id = VALUES(user_id),
--   problem_id = VALUES(problem_id),
--   code = VALUES(code),
--   status = VALUES(status),
--   submitted_at = VALUES(submitted_at);

-- INSERT INTO submission (id, user_id, problem_id, code, status, submitted_at)
-- VALUES (2, 2, 1, 'System.out.println("Test")', 'Wrong Answer', NOW())
-- ON DUPLICATE KEY UPDATE
--   user_id = VALUES(user_id),
--   problem_id = VALUES(problem_id),
--   code = VALUES(code),
--   status = VALUES(status),
--   submitted_at = VALUES(submitted_at);

-- INSERT INTO submission (id, user_id, problem_id, code, status, submitted_at)
-- VALUES (3, 2, 2, 'System.out.println("Hello")', 'Wrong Answer', NOW()) -- Updated status according to expected_output
-- ON DUPLICATE KEY UPDATE
--   user_id = VALUES(user_id),
--   problem_id = VALUES(problem_id),
--   code = VALUES(code),
--   status = VALUES(status),
--   submitted_at = VALUES(submitted_at);

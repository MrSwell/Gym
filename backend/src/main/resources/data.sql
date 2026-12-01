-- Default membership plans (INSERT IGNORE so re-running the app does not duplicate them)
INSERT IGNORE INTO membership_plan (name, price, active) VALUES
  ('DAY', 7000, TRUE),
  ('BIWEEKLY', 30000, TRUE),
  ('MONTHLY', 65000, TRUE),
  ('YEARLY', 350000, TRUE);

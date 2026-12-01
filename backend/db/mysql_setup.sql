-- Run this from the terminal to create the database:
--   mysql -u root -p < db/mysql_setup.sql
-- Tables are created automatically by Hibernate on first app startup,
-- and data.sql seeds the default membership plans.
CREATE DATABASE IF NOT EXISTS gym_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

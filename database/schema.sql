-- MySQL schema equivalent to the table managed by Hibernate.
CREATE DATABASE IF NOT EXISTS travel_cab;
USE travel_cab;

CREATE TABLE IF NOT EXISTS booking (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  passenger_name VARCHAR(120) NOT NULL,
  phone VARCHAR(30) NOT NULL,
  email VARCHAR(160) NOT NULL,
  pickup_location VARCHAR(200) NOT NULL,
  dropoff_location VARCHAR(200) NOT NULL,
  cab_type VARCHAR(20) NOT NULL,
  created_at TIMESTAMP(6) NOT NULL
);

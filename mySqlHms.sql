CREATE DATABASE hms_db;

USE hms_db;
SHOW TABLES;
DESC users;
DROP DATABASE hms_db;
CREATE DATABASE hms_db;
INSERT INTO rooms (room_number, room_type, price, status)
VALUES
('101', 'SINGLE', 2000, 'AVAILABLE'),
('102', 'SINGLE', 2200, 'AVAILABLE');

INSERT INTO rooms (room_number, room_type, price, status)
VALUES
('201', 'DOUBLE', 3000, 'AVAILABLE'),
('202', 'DOUBLE', 3200, 'AVAILABLE');

INSERT INTO rooms (room_number, room_type, price, status)
VALUES
('301', 'DELUXE', 4500, 'AVAILABLE'),
('302', 'DELUXE', 5000, 'AVAILABLE');

SELECT * FROM rooms;

SELECT user_id, username FROM users;
SELECT room_id, room_number FROM rooms;

INSERT INTO bookings
(booking_id, user_id, room_id, check_in, check_out, total_amount, status)
VALUES
(
  'BKG1001',
  '1', 
  2,                                     -- room_id
  '2026-01-10',
  '2026-01-12',
  9000,
  'CONFIRMED'
);


INSERT INTO bookings
(booking_id, user_id, room_id, check_in, check_out, total_amount, status)
VALUES
(
  'BKG1003',
  '1',
  2,
  '2026-02-01',
  '2026-02-03',
  6000,
  'CANCELLED'
);


INSERT INTO bookings
(booking_id, user_id, room_id, check_in, check_out, total_amount, status)
VALUES
(
  'BKG1001',
  '1', 
  1,                                     -- room_id
  '2026-01-10',
  '2026-01-12',
  9000,
  'CONFIRMED'
);

select * from bookings;
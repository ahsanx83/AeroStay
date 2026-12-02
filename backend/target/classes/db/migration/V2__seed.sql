-- admin@hotel.local / Admin@123!
INSERT INTO users (id, full_name, email, password_hash, role, created_at)
VALUES ('11111111-1111-1111-1111-111111111111', 'Administrator',
        'admin@hotel.local',
        '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
        'ADMIN', NOW());

INSERT INTO rooms (id, hotel_name, city, room_type, price_per_night, total_rooms, available_rooms, version) VALUES
 ('aaaaaaaa-0001-0000-0000-000000000001', 'The Grand Dhaka', 'Dhaka', 'Deluxe', 120.00, 20, 20, 0),
 ('aaaaaaaa-0002-0000-0000-000000000002', 'Pan Pacific Sonargaon', 'Dhaka', 'Suite', 250.00, 10, 10, 0),
 ('aaaaaaaa-0003-0000-0000-000000000003', 'The Ritz London', 'London', 'Classic', 450.00, 30, 30, 0),
 ('aaaaaaaa-0004-0000-0000-000000000004', 'Premier Inn Heathrow', 'London', 'Standard', 95.00, 50, 50, 0),
 ('aaaaaaaa-0005-0000-0000-000000000005', 'Marina Bay Sands', 'Singapore', 'Deluxe', 380.00, 40, 40, 0),
 ('aaaaaaaa-0006-0000-0000-000000000006', 'Hotel New York Palace', 'New York', 'Standard', 210.00, 25, 25, 0);

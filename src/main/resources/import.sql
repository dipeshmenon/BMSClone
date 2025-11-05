INSERT INTO movie (id, title) VALUES (1, 'Inception');
INSERT INTO show (id, movie_id, start_time) VALUES (1, 1, '2025-11-05 18:00:00');
INSERT INTO seat (id, seat_number, status, show_id) VALUES
(1, 'A1', 'AVAILABLE', 1),
(2, 'A2', 'AVAILABLE', 1),
(3, 'A3', 'AVAILABLE', 1);

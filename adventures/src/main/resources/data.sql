INSERT INTO adventure_categories (name, description) VALUES ('Vodeni sportovi', 'Avanture na vodi - rafting, kajak, ronjenje i slicno');
INSERT INTO adventure_categories (name, description) VALUES ('Planinarenje', 'Trekking i planinarske ture razlicitih tezina');
INSERT INTO adventure_categories (name, description) VALUES ('Ekstremni sportovi', 'Slobodan pad, bungee jumping, zip-line i ostalo');
INSERT INTO adventure_categories (name, description) VALUES ('Kulturne ture', 'Istorijska mesta, muzejske ture i lokalna kultura');
INSERT INTO adventure_categories (name, description) VALUES ('Konjicke ture', 'Jahanje i izleti na konjima kroz prirodu');


INSERT INTO adventures (category_id, title, description, difficulty_level, base_price) VALUES (1, 'Rafting na Tari', 'Uzbudljiv rafting kroz Kanjon Tare, najdublji kanjon u Evropi.', 'SREDNJA', 4500.00);
INSERT INTO adventures (category_id, title, description, difficulty_level, base_price) VALUES (1, 'Kajak na Drini', 'Relaksirajuca tura kajakom uz predivne pejzaze.', 'LAKA', 2500.00);
INSERT INTO adventures (category_id, title, description, difficulty_level, base_price) VALUES (2, 'Trekking Kopaonik', 'Jednodnevna planinarska tura po Kopaoniku.', 'LAKA', 1800.00);
INSERT INTO adventures (category_id, title, description, difficulty_level, base_price) VALUES (2, 'Uspon na Midzor', 'Uspinjanje na najvisi vrh Srbije (2169 m).', 'TESKA', 3200.00);
INSERT INTO adventures (category_id, title, description, difficulty_level, base_price) VALUES (3, 'Zip-line Zlatibor', 'Adrenalinsko klizanje sajlom iznad Zlatibora.', 'SREDNJA', 2000.00);
INSERT INTO adventures (category_id, title, description, difficulty_level, base_price) VALUES (3, 'Bungee jumping Djerdap', 'Skok sa mosta iznad Djerdapske klisure.', 'TESKA', 5500.00);
INSERT INTO adventures (category_id, title, description, difficulty_level, base_price) VALUES (4, 'Tura Kalemegdan', 'Vodjena tura kroz istorijsku tvrdjavu Kalemegdan.', 'LAKA', 900.00);
INSERT INTO adventures (category_id, title, description, difficulty_level, base_price) VALUES (5, 'Konjicka tura Fruska Gora', 'Poludnevni izlet na konjima kroz Frusku Goru.', 'LAKA', 3000.00);


INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy) VALUES (1, TIMESTAMP '2026-06-01 09:00:00', TIMESTAMP '2026-06-01 17:00:00', 12, 0);
INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy) VALUES (1, TIMESTAMP '2026-06-08 09:00:00', TIMESTAMP '2026-06-08 17:00:00', 12, 5);
INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy) VALUES (2, TIMESTAMP '2026-06-05 08:00:00', TIMESTAMP '2026-06-05 14:00:00', 8, 2);
INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy) VALUES (3, TIMESTAMP '2026-06-10 10:00:00', TIMESTAMP '2026-06-10 16:00:00', 20, 0);
INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy) VALUES (4, TIMESTAMP '2026-07-15 07:00:00', TIMESTAMP '2026-07-15 18:00:00', 6, 1);
INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy) VALUES (5, TIMESTAMP '2026-06-20 11:00:00', TIMESTAMP '2026-06-20 13:00:00', 15, 8);
INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy) VALUES (6, TIMESTAMP '2026-08-01 10:00:00', TIMESTAMP '2026-08-01 12:00:00', 4, 0);
INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy) VALUES (7, TIMESTAMP '2026-06-15 10:00:00', TIMESTAMP '2026-06-15 12:30:00', 25, 10);
INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy) VALUES (8, TIMESTAMP '2026-06-22 09:00:00', TIMESTAMP '2026-06-22 14:00:00', 10, 3);


INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (1, 'Prsluk za spasavanje', TRUE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (1, 'Kaciga', TRUE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (1, 'Odelo', FALSE);

INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (3, 'Planinarske cizme', TRUE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (3, 'Ranac (20-30L)', TRUE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (3, 'Kisna kabanica', FALSE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (3, 'Stapovi za hodanje', FALSE);

INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (4, 'Planinarske cizme', TRUE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (4, 'Kaciga', TRUE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (4, 'Sajla i karabiner', TRUE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (4, 'Rukavice', TRUE);

INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (5, 'Sportska obuca', TRUE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (5, 'Rukavice', FALSE);

INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (6, 'Sportska obuca', TRUE);

INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (8, 'Jahacki slem', TRUE);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (8, 'Duge pantalone', TRUE);


INSERT INTO adventure_reviews (adventure_id, rating, comment, created_at) VALUES (1, 5, 'Nezaboravno iskustvo! Vodic je bio odlican.', TIMESTAMP '2026-05-10 14:30:00');
INSERT INTO adventure_reviews (adventure_id, rating, comment, created_at) VALUES (1, 4, 'Odlicno, jedino malo hladna voda ali to je normalno.', TIMESTAMP '2026-05-12 09:15:00');
INSERT INTO adventure_reviews (adventure_id, rating, comment, created_at) VALUES (2, 5, 'Savrseno za pocetnike, preporucujem svima!', TIMESTAMP '2026-05-08 16:00:00');
INSERT INTO adventure_reviews (adventure_id, rating, comment, created_at) VALUES (3, 4, 'Lepa tura, jedino malo kratka.', TIMESTAMP '2026-05-20 11:00:00');
INSERT INTO adventure_reviews (adventure_id, rating, comment, created_at) VALUES (4, 5, 'Tesko ali vredi svakog koraka!', TIMESTAMP '2026-04-28 18:00:00');
INSERT INTO adventure_reviews (adventure_id, rating, comment, created_at) VALUES (5, 5, 'Cist adrenalin!', TIMESTAMP '2026-05-15 13:45:00');
INSERT INTO adventure_reviews (adventure_id, rating, comment, created_at) VALUES (7, 3, 'Zanimljivo ali tura je bila malo ubrzana.', TIMESTAMP '2026-05-01 10:30:00');
INSERT INTO adventure_reviews (adventure_id, rating, comment, created_at) VALUES (8, 5, 'Predivna priroda i divni konji!', TIMESTAMP '2026-05-18 15:00:00');
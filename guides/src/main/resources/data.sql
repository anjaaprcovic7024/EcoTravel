INSERT INTO languages (language_name, language_code) VALUES ('Srpski', 'sr');
INSERT INTO languages (language_name, language_code) VALUES ('Engleski', 'en');
INSERT INTO languages (language_name, language_code) VALUES ('Nemacki', 'de');
INSERT INTO languages (language_name, language_code) VALUES ('Italijanski', 'it');
INSERT INTO languages (language_name, language_code) VALUES ('Francuski', 'fr');
INSERT INTO languages (language_name, language_code) VALUES ('Spanski', 'es');


INSERT INTO guides (first_name, last_name, bio, rating) VALUES ('Marko', 'Petrovic', 'Iskusni planinski vodic sa 10 godina iskustva. Specijalizovan za trekking i alpinizam.', 4.9);
INSERT INTO guides (first_name, last_name, bio, rating) VALUES ('Jelena', 'Nikolic', 'Sertifikovani vodic za vodene sportove i ekoloske ture. Pricljiva i puna entuzijazma.', 4.7);
INSERT INTO guides (first_name, last_name, bio, rating) VALUES ('Stefan', 'Jovanovic', 'Vodic za ekstremne sportove i avanturisticke aktivnosti. Bivsi takmicar u paraglajdingu.', 4.8);
INSERT INTO guides (first_name, last_name, bio, rating) VALUES ('Ana', 'Djordjevic', 'Istoricar i kulturni vodic sa dugogodisnjim iskustvom po srbijanskim gradovima.', 4.6);
INSERT INTO guides (first_name, last_name, bio, rating) VALUES ('Nikola', 'Milosevic', 'Konjicki vodic i trener jahanja. Odrastao na farmi sa konjima.', 4.5);


INSERT INTO guide_languages (guide_id, language_id) VALUES (1, 1);
INSERT INTO guide_languages (guide_id, language_id) VALUES (1, 2);
INSERT INTO guide_languages (guide_id, language_id) VALUES (1, 3);

INSERT INTO guide_languages (guide_id, language_id) VALUES (2, 1);
INSERT INTO guide_languages (guide_id, language_id) VALUES (2, 2);
INSERT INTO guide_languages (guide_id, language_id) VALUES (2, 4);

INSERT INTO guide_languages (guide_id, language_id) VALUES (3, 1);
INSERT INTO guide_languages (guide_id, language_id) VALUES (3, 2);
INSERT INTO guide_languages (guide_id, language_id) VALUES (3, 6);

INSERT INTO guide_languages (guide_id, language_id) VALUES (4, 1);
INSERT INTO guide_languages (guide_id, language_id) VALUES (4, 2);
INSERT INTO guide_languages (guide_id, language_id) VALUES (4, 5);
INSERT INTO guide_languages (guide_id, language_id) VALUES (4, 4);

INSERT INTO guide_languages (guide_id, language_id) VALUES (5, 1);
INSERT INTO guide_languages (guide_id, language_id) VALUES (5, 2);


INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (1, 'Sertifikat gorskog vodica', 'Planinski savez Srbije', DATE '2027-12-31');
INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (1, 'Prva pomoc', 'Crveni krst Srbije', DATE '2026-11-30');

INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (2, 'Instruktor kajaka i raftinga', 'Vodni sportovi Srbije', DATE '2028-06-30');
INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (2, 'Prva pomoc', 'Crveni krst Srbije', DATE '2027-03-31');
INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (2, 'Ronilacki sertifikat PADI OW', 'PADI International', DATE '2026-09-15');

INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (3, 'Licenca za zip-line instruktora', 'Adrenalin Sport Asocijacija', DATE '2027-05-01');
INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (3, 'Paraglajding pilot licenca A', 'Aero savez Srbije', DATE '2026-12-31');
INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (3, 'Prva pomoc', 'Crveni krst Srbije', DATE '2027-01-15');

INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (4, 'Licencirani turisticki vodic', 'Turisticka organizacija Srbije', DATE '2028-01-01');

INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (5, 'Instruktor jahanja', 'Konjicki savez Srbije', DATE '2027-08-31');
INSERT INTO certifications (guide_id, name, issuing_body, expiry_date) VALUES (5, 'Prva pomoc', 'Crveni krst Srbije', DATE '2026-10-01');
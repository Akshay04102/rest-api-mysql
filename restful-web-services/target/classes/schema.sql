INSERT INTO user_details (id , name, birth_date)
VALUES(1001,'Akshay', current_date()),
(1002,'Harshad', current_date()),
(1003,'Jadhav', current_date());


INSERT INTO post (id , description, user_id)
VALUES(201,'I want to learn AWS', 1001),
(202,'I want to learn Java', 1001),
(203,'I want to learn Python', 1002),
(204,'I want to learn Maths', 1002),
(205,'I want to learn Hindi', 1003),
(206,'I want to learn English', 1003);
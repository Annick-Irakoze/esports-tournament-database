-- Drop database if it exists and create a new one

CREATE DATABASE IF NOT EXISTS AnnickIrakozeEsportsDB;
USE AnnickIrakozeEsportsDB;
DROP TABLE IF EXISTS TEAM_MEMBERSHIPS;
DROP TABLE IF EXISTS TEAM;
DROP TABLE IF EXISTS GAME;
DROP TABLE IF EXISTS GENRE;
DROP TABLE IF EXISTS PLAYER;
DROP TABLE IF EXISTS PAYMENT_METHOD;



-- Create the GENRE table
CREATE TABLE GENRE (
    genreID INT AUTO_INCREMENT PRIMARY KEY,
    genreName VARCHAR(255) NOT NULL UNIQUE,
    genreDesc TEXT
);

-- Create the GAME table
CREATE TABLE GAME (
    gameCode VARCHAR(10) PRIMARY KEY,
    title VARCHAR(255) NOT NULL UNIQUE,
    genreID INT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    gameDesc TEXT,
    FOREIGN KEY (genreID) REFERENCES GENRE(genreID) ON DELETE CASCADE ON UPDATE CASCADE
);

-- Create the PAYMENT_METHOD table
CREATE TABLE PAYMENT_METHOD (
    paymentCode INT AUTO_INCREMENT PRIMARY KEY,
    paymentDesc VARCHAR(255) NOT NULL,
    paymentDetails TEXT,
    paidAmount DECIMAL(10,2) NOT NULL
);

-- Create the PLAYER table
CREATE TABLE PLAYER (
    playerID INT AUTO_INCREMENT PRIMARY KEY,
    firstName VARCHAR(100) NOT NULL,
    lastName VARCHAR(100) NOT NULL,
    dateOfBirth DATE NOT NULL, 
    country VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    paymentCode INT,
    FOREIGN KEY (paymentCode) REFERENCES PAYMENT_METHOD(paymentCode) ON DELETE SET NULL ON UPDATE CASCADE
);

-- Create the TEAM table
CREATE TABLE TEAM (
    teamID INT AUTO_INCREMENT PRIMARY KEY,
    teamName VARCHAR(255) NOT NULL UNIQUE,
    creationDate DATE NOT NULL,
    gameCode VARCHAR(10) NOT NULL,
    FOREIGN KEY (gameCode) REFERENCES GAME(gameCode) ON DELETE CASCADE ON UPDATE CASCADE
);

-- Create the TEAM_MEMBERSHIPS table
CREATE TABLE TEAM_MEMBERSHIPS (
    membershipID INT AUTO_INCREMENT PRIMARY KEY,
    teamID INT NOT NULL,
    playerID INT NOT NULL,
    UNIQUE (teamID, playerID), -- Ensures a player can only be in a team once
    FOREIGN KEY (teamID) REFERENCES TEAM(teamID) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (playerID) REFERENCES PLAYER(playerID) ON DELETE CASCADE ON UPDATE CASCADE
);
INSERT INTO GENRE (genreID, genreName, genreDesc) VALUES
(1, 'Action', 'Games that focus on physical challenges, including hand-eye coordination and reaction-time.'),
(2, 'Strategy', 'Games that require players to use decision-making skills to outsmart opponents, often involving resource management or tactical planning.'),
(3, 'Simulation', 'Games that simulate real-world activities or situations, providing a realistic experience of a specific activity or environment.'),
(4, 'Adventure', 'Games that focus on exploration, story, and puzzle-solving, often with a narrative-driven experience.'),
(5, 'Sports', 'Games that simulate physical sports and activities, including both realistic and arcade-style gameplay.'),
(6, 'Real-Time Strategy', 'Games that involve the management of resources and strategic planning in real-time, often featuring combat between large-scale armies or factions.'),
(7, 'Educational', 'Games designed to educate players on specific subjects, often through interactive and immersive experiences.'),
(8, 'Historical', 'Games that are set in or based on real historical events, aiming to either educate or provide entertainment based on history.');
INSERT INTO GAME (gameCode, title, genreID, price, gameDesc) VALUES
('APEXLGM987', 'Apex Legends', 3, 0.00, 'A fast-paced battle royale shooter with unique characters and abilities.'),
('APOSTLJRN4', 'Apostle Journey', 2, 10.99, 'A story-driven RPG where players experience the lives and missions of the Apostles.'),
('ARMORGOD10', 'Armor of God', 1, 9.99, 'An action-packed game where players equip spiritual armor and battle against forces of darkness.'),
('BATROYALX1', 'Battle Royale X', 1, 59.99, 'A last-man-standing action game'),
('BIBLEQST01', 'Bible Quest', 7, 9.99, 'An interactive adventure game that challenges players with Bible trivia and faith-based missions.'),
('DAVIDGOL33', 'David & Goliath', 1, 12.99, 'A heroic action game where players step into the shoes of David and face Goliath in epic battles.'),
('EMPBUILD01', 'Empire Builder', 2, 39.99, 'A deep and complex strategy game'),
('FISHMEN66', 'Fishers of Men', 2, 8.99, 'A strategy and resource management game where players build churches and spread the Gospel.'),
('FLIGHTSIM1', 'Flight Simulator Pro', 3, 49.99, 'Realistic flight simulation game'),
('HOLYLAND55', 'Holy Land Explorer', 4, 15.99, 'A historical adventure game exploring biblical locations and solving faith-based puzzles.'),
('JESUSWAY77', 'The Jesus Way', 3, 11.99, 'A narrative-driven game that allows players to follow Jesus’ teachings and help people in need.'),
('MINECRFT78', 'Minecraft', 4, 26.95, 'A sandbox survival game where players can build and explore infinite worlds.'),
('NOAHSARK22', 'Noah’s Ark Adventure', 8, 14.99, 'A survival and strategy game where players help Noah gather animals and prepare for the flood.'),
('PUBG222333', 'PUBG: Battlegrounds', 3, 29.99, 'A battle royale shooter focused on realism and strategic gameplay.'),
('REVELATN99', 'Revelation: End Times', 6, 17.99, 'A futuristic action-strategy game based on the prophecies in the Book of Revelation.'),
('ROCKETL999', 'Rocket League', 5, 19.99, 'A unique mix of soccer and high-speed car gameplay.'),
('STARCRFT99', 'Starcraft II', 6, 39.99, 'A legendary real-time strategy game with deep tactical elements.'),
('TENTPLAW88', 'Ten Plagues Challenge', 5, 13.49, 'A strategy game where players take on the role of Moses, leading the Israelites to freedom.'),
('VALORANT55', 'Valorant', 1, 0.00, 'A tactical first-person shooter with character-based abilities.');
INSERT INTO PAYMENT_METHOD (paymentCode, paymentDesc, paymentDetails, paidAmount) VALUES
(1, 'Credit Card', 'Visa ****1234', 59.99),
(2, 'PayPal', 'user@example.com', 39.99),
(3, 'Cryptocurrency', 'Bitcoin Wallet 1A2B...', 49.99),
(4, 'Credit Card - Visa', 'Visa credit card payment', 100.00),
(5, 'Credit Card - MasterCard', 'MasterCard credit card payment', 150.00),
(6, 'PayPal', 'PayPal online payment method', 75.50),
(7, 'Bank Transfer', 'Direct bank transfer payment', 200.00),
(8, 'Bitcoin', 'Payment using Bitcoin cryptocurrency', 50.00),
(9, 'Gift Card', 'Prepaid gift card for payments', 25.00),
(10, 'Apple Pay', 'Payment through Apple Pay', 120.00),
(11, 'Google Pay', 'Payment through Google Pay', 130.00),
(12, 'Stripe', 'Stripe payment processor', 80.00),
(13, 'Amazon Pay', 'Payment through Amazon Pay', 60.00),
(14, 'Direct Debit', 'Payment by automatic bank withdrawal', 90.00),
(15, 'Cash on Delivery', 'Pay in cash when delivery is made', 40.00),
(16, 'Check', 'Payment by personal check', 55.00),
(17, 'Money Order', 'Payment by postal money order', 70.00),
(18, 'Bank Draft', 'Payment through bank draft', 110.00),
(19, 'AliPay', 'Payment via AliPay online payment platform', 95.00),
(20, 'WeChat Pay', 'Payment through WeChat Pay', 85.00),
(21, 'Samsung Pay', 'Payment through Samsung Pay', 105.00),
(22, 'Klarna', 'Pay later option via Klarna', 150.00),
(23, 'Venmo', 'Payment using Venmo app', 40.00);

INSERT INTO PLAYER (playerID, firstName, lastName, dateOfBirth, country, email, password, paymentCode) VALUES
(101, 'John', 'Doe', '1995-07-20', 'USA', 'johndoe@example.com', 'securepass123', 1),
(102, 'Alice', 'Smith', '1998-12-15', 'UK', 'alicesmith@example.com', 'mypassword456', 2),
(103, 'Bob', 'Johnson', '2000-05-30', 'Canada', 'bobjohnson@example.com', 'letmein789', 3),
(104, 'John', 'Edwards', '1995-08-15', 'USA', 'johne@example.com', 'SecurePass123', 3),
(105, 'Alice', 'Smith', '2000-05-20', 'Canada', 'alice.smith@example.com', 'AliceStrong1', 4),
(106, 'Bob', 'Johnson', '1998-12-10', 'UK', 'bobj@example.com', 'BobGameKing77', 15),
(107, 'Emily', 'Davis', '1997-09-05', 'Australia', 'emily.davis@example.com', 'Em1lySecure!', 4),
(108, 'Michael', 'Brown', '1996-04-30', 'Germany', 'michael.b@example.com', 'Mike#Gaming99', 5),
(109, 'Samantha', 'Wilson', '2001-06-14', 'France', 'samantha.wilson@example.com', 'SamPass$$22', 5),
(110, 'David', 'Martinez', '1999-03-21', 'Spain', 'david.m@example.com', 'D@veSecure!', 6),
(111, 'Sophia', 'Taylor', '2002-07-12', 'Italy', 'sophia.t@example.com', 'Sophi4$Best!', 17),
(112, 'James', 'Anderson', '1994-10-02', 'USA', 'james.anderson@example.com', 'JamesGamePro99', 8),
(113, 'Olivia', 'Thomas', '2003-11-25', 'Netherlands', 'olivia.t@example.com', 'Oli$$Play1', 9),
(114, 'Daniel', 'Harris', '1995-01-18', 'Sweden', 'daniel.h@example.com', 'DanSecure#33', 10),
(115, 'Emma', 'White', '2000-08-09', 'Norway', 'emma.w@example.com', 'EmmaGaming88', 11),
(116, 'Liam', 'King', '1997-02-14', 'Denmark', 'liam.k@example.com', 'LiamG4me2024', 12),
(117, 'Ava', 'Scott', '1998-07-19', 'Brazil', 'ava.s@example.com', 'Ava_Gamer_19', 13),
(118, 'Noah', 'Lewis', '1996-06-07', 'Mexico', 'noah.l@example.com', 'NoahSecure!55', 13),
(119, 'Mia', 'Hall', '1999-12-30', 'Japan', 'mia.h@example.com', 'MiaGameQueen!', 13),
(120, 'Ethan', 'Allen', '2001-03-05', 'China', 'ethan.a@example.com', 'EthanG@ming33', 14),
(121, 'Isabella', 'Young', '2002-01-22', 'India', 'isabella.y@example.com', 'Bella$$22', 5),
(122, 'Lucas', 'Wright', '1994-09-17', 'South Korea', 'lucas.w@example.com', 'LucasKGame!', 16),
(123, 'Amelia', 'Walker', '1995-04-11', 'Russia', 'amelia.w@example.com', 'Amelia123Secure', 16),
(124, 'Mason', 'Robinson', '1998-11-03', 'USA', 'mason.r@example.com', 'MasonGamer77', 7),
(125, 'Harper', 'Perez', '1996-10-26', 'Argentina', 'harper.p@example.com', 'HarperPlay99', 19),
(126, 'Logan', 'Campbell', '1997-05-15', 'UK', 'logan.c@example.com', 'LoganSecurePlay', 21),
(127, 'Evelyn', 'Mitchell', '1999-08-22', 'Germany', 'evelyn.m@example.com', 'EveGaming2024', 18),
(128, 'Alexander', 'Carter', '2000-02-10', 'Italy', 'alex.c@example.com', 'Alex_Gamer_1!', 13),
(129, 'Charlotte', 'Roberts', '2003-06-08', 'Sweden', 'charlotte.r@example.com', 'CharlottePW#1', 23),
(130, 'Benjamin', 'Phillips', '1995-12-18', 'Canada', 'benjamin.p@example.com', 'Ben!Gamer321', 22),
(131, 'Victoria', 'Evans', '1996-03-29', 'Australia', 'victoria.e@example.com', 'VictoriaP@ss77', 13),
(132, 'Sebastian', 'Torres', '1998-07-16', 'Spain', 'sebastian.t@example.com', 'Seb@Game99', 10),
(133, 'Scarlett', 'Flores', '2001-09-05', 'France', 'scarlett.f@example.com', 'ScarlettG#88', 10);





INSERT INTO TEAM (TeamID, TeamName, creationDate, gameCode) VALUES
(201, 'Warriors', '2023-03-01', 'BATROYALX1'),
(202, 'Empire Masters', '2022-08-15', 'EMPBUILD01'),
(203, 'Sky Flyers', '2024-01-10', 'FLIGHTSIM1'),
(204, 'Battle Storm', '2023-06-20', 'BATROYALX1'),
(205, 'Empire Builders', '2023-02-10', 'EMPBUILD01'),
(206, 'Sky Kings', '2024-02-05', 'FLIGHTSIM1'),
(207, 'Bible Champions', '2024-03-01', 'BIBLEQST01'),
(208, 'Ark Seekers', '2023-05-17', 'NOAHSARK22'),
(209, 'David’s Army', '2023-11-25', 'DAVIDGOL33'),
(210, 'Apostles of Light', '2023-12-15', 'APOSTLJRN4'),
(211, 'Holy Crusaders', '2024-01-22', 'HOLYLAND55'),
(212, 'Fishermen’s Guild', '2023-08-30', 'FISHMEN66'),
(213, 'Way of Jesus', '2023-09-10', 'JESUSWAY77'),
(214, 'Plague Bearers', '2023-10-05', 'TENTPLAW88'),
(215, 'End Times Warriors', '2024-02-20', 'REVELATN99'),
(216, 'Armor Knights', '2024-01-01', 'ARMORGOD10'),
(217, 'Crafting Legends', '2023-07-11', 'MINECRFT78'),
(218, 'Legends of Apex', '2024-03-02', 'APEXLGM987'),
(219, 'Valor Vanguard', '2024-02-18', 'VALORANT55'),
(220, 'Battleground Kings', '2024-01-12', 'PUBG222333');

INSERT INTO TEAM_MEMBERSHIPS (membershipID, teamID, playerID) VALUES
(301, 201, 101),
(302, 201, 105),
(303, 201, 110),
(304, 202, 102),
(305, 202, 106),
(306, 202, 111),
(307, 203, 103),
(308, 203, 107),
(309, 203, 112),
(310, 204, 104),
(311, 204, 108),
(312, 204, 113),
(313, 205, 105),
(314, 205, 109),
(315, 205, 114),
(316, 206, 106),
(317, 206, 110),
(318, 206, 115),
(319, 207, 107),
(320, 207, 111),
(321, 207, 116),
(322, 208, 108),
(323, 208, 112),
(324, 208, 117),
(325, 209, 109),
(326, 209, 113),
(327, 209, 118),
(328, 210, 110),
(329, 210, 114),
(330, 210, 119),
(331, 211, 111),
(332, 211, 115),
(333, 211, 120),
(334, 212, 112),
(335, 212, 116),
(336, 212, 121),
(337, 213, 113),
(338, 213, 117),
(339, 213, 122),
(340, 214, 114),
(341, 214, 118),
(342, 214, 123),
(343, 215, 115),
(344, 215, 119),
(345, 215, 124),
(346, 216, 116),
(347, 216, 120),
(348, 216, 125),
(349, 217, 117),
(350, 217, 121),
(351, 217, 126),
(352, 218, 118),
(353, 218, 122),
(354, 218, 127),
(355, 219, 119),
(356, 219, 123),
(357, 219, 128),
(358, 220, 120),
(359, 220, 124),
(360, 220, 129);



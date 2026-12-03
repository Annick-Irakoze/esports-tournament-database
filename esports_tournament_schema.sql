DROP TABLE IF EXISTS TournamentDetail;
DROP TABLE IF EXISTS Tournament;
DROP TABLE IF EXISTS Cart;
DROP TABLE IF EXISTS Team;
DROP TABLE IF EXISTS Player;
DROP TABLE IF EXISTS PaymentMethod;
DROP TABLE IF EXISTS Game;
DROP TABLE IF EXISTS Genre;

CREATE TABLE Genre (
  Genre_id INTEGER PRIMARY KEY,
  genre_name VARCHAR(100),
  genre_desc VARCHAR(255)
);


CREATE TABLE Game (
  Game_code INTEGER PRIMARY KEY,
  Title VARCHAR(100),
  Genre_id INTEGER,
  Price INTEGER,
  Gamedesc VARCHAR(255),
  FOREIGN KEY (Genre_id) REFERENCES Genre(Genre_id)
);


CREATE TABLE PaymentMethod (
  paymentCode INTEGER PRIMARY KEY,
  paymentDesc VARCHAR(100)
);


CREATE TABLE Player (
  Player_id INTEGER PRIMARY KEY,
  FName VARCHAR(50),
  Lname VARCHAR(50),
  country VARCHAR(50),
  email VARCHAR(100),
  password VARCHAR(100),
  paymentCode INTEGER,
  paymentDetails VARCHAR(255),
  FOREIGN KEY (paymentCode) REFERENCES PaymentMethod(paymentCode)
);

CREATE TABLE Team (
  TeamID INTEGER PRIMARY KEY,
  TeamName VARCHAR(100),
  Country VARCHAR(50),
  CreationDate DATE
);

-- Create Cart table (junction table between Player and Game)
CREATE TABLE Cart (
  PlayerID INTEGER,
  GameCode INTEGER,
  Game_qty INTEGER,
  PRIMARY KEY (PlayerID, GameCode),
  FOREIGN KEY (PlayerID) REFERENCES Player(Player_id),
  FOREIGN KEY (GameCode) REFERENCES Game(Game_code)
);

-- Create Tournament table
CREATE TABLE Tournament (
  TournamentID INTEGER PRIMARY KEY,
  PlayerID INTEGER,
  tournamentDate DATE,
  FOREIGN KEY (PlayerID) REFERENCES Player(Player_id)
);

CREATE TABLE TournamentDetail (
  Game_code INTEGER,
  TournamentID INTEGER,
  `Rank` INTEGER,
  prizeWon VARCHAR(100),
  PRIMARY KEY (Game_code, TournamentID),
  FOREIGN KEY (Game_code) REFERENCES Game(Game_code),
  FOREIGN KEY (TournamentID) REFERENCES Tournament(TournamentID)
);

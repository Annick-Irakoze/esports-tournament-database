# Esports Tournament Database

A relational database I designed and built in MySQL for my Database Development class (CIT 306) at Oral Roberts University. It stores the information an esports platform needs: the games it sells, the players who buy and play them, their payment methods and shopping carts, their teams, and the tournaments they compete in, including ranks and prizes.

## The design

The database has eight tables:

- **Genre** - the kinds of games, like action or strategy
- **Game** - each game, its price, and the genre it belongs to
- **PaymentMethod** - the ways players can pay
- **Player** - each registered player and the payment method they use
- **Team** - the teams players compete on
- **Cart** - what each player has put in their shopping cart. This table connects players and games, because one player can buy many games and one game can be bought by many players
- **Tournament** - each tournament and the player taking part in it
- **TournamentDetail** - which games were played in each tournament, with the rank reached and the prize won

![ER diagram](er_diagram.jpg)

The diagram above is the model I built in MySQL Workbench. Every table has a primary key, and the tables are connected with foreign keys so the data stays consistent. For example, a game cannot be added to a cart unless it exists, and a tournament result cannot point to a tournament that is not in the database. The Cart and TournamentDetail tables use combined keys, made of two columns together, because one row in them is only unique as a pair.

My full notes on why each key was chosen are in [design_rationale.md](design_rationale.md).

## Files

- `esports_tournament_schema.sql` - the SQL script that creates all eight tables
- `build_and_sample_data.sql` - a second script that builds the core tables (genres, games, payment methods, players, teams, and team memberships) and loads them with sample data, so the database can be run and tested right away
- `er_diagram.jpg` - the entity relationship diagram from MySQL Workbench
- `design_rationale.md` - my class notes on the primary key and foreign key choices
- `java_app` - the Java program described below

## The Java application

In the same class, I also built a Java program called ORU E-Sports that connects to this database using JDBC. It is a console app. Players can log in with their email, register a new account, look at the games and teams, and add games to their cart. The player never sees SQL. The program writes and runs the SQL for them behind the screen.

The database work sits in a class called DBDataSource. Each table also has a matching Java class, like Player, Team, and Game. The program was built in NetBeans and uses the MySQL Connector/J driver to talk to the database.

## How to run it

Open either script in MySQL Workbench and run it. The sample data script creates the database first if it does not exist yet.

All of the data in these scripts is sample data I made up for the class project. The names, emails, and passwords are not real.

## Tools

MySQL, MySQL Workbench, SQL. In the same class, we also connected a Java program to the database using JDBC, so the database could be used by an application, not just queried by hand.

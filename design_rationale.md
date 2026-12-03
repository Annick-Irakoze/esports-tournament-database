# Design rationale: primary keys and foreign keys

From my Database Development class project notes.

## Primary keys

- **Game (Game_code):** Each game has a unique code assigned to it by the system. This ensures that no two games can have the same identifier.
- **Genre (Genre_id):** Each game genre has a unique identifier, so games can be categorized efficiently.
- **PaymentMethod (paymentCode):** Each payment method has a unique code, so different payment options are uniquely identified when associated with players.
- **Player (Player_id):** Each player has a unique ID. This identifies each player for tracking purchases and participation in tournaments.
- **Team (TeamID):** Each team has a unique identifier, so teams are uniquely referenced in competitions and player affiliations.
- **Cart (Player_id, Game_code):** Each combination of player and game added to the cart is unique.
- **Tournament (TournamentID):** Each tournament has a unique identifier, which allows tracking of tournaments and their participating players.
- **TournamentDetail (Game_code, TournamentID):** Each game in a specific tournament is uniquely identified.

## Foreign keys

- **Game.Genre_id references Genre.Genre_id:** Links games to their genres, ensuring each game belongs to a valid genre.
- **Player.paymentCode references PaymentMethod.paymentCode:** Associates each player with a valid payment method.
- **Cart.Player_id references Player.Player_id:** Ensures that only registered players can add games to a cart.
- **Cart.Game_code references Game.Game_code:** Ensures that only existing games can be added to a cart.
- **Tournament.PlayerID references Player.Player_id:** Ensures that only registered players can participate in tournaments.
- **TournamentDetail.Game_code references Game.Game_code:** Ensures that only existing games can be included in tournament records.
- **TournamentDetail.TournamentID references Tournament.TournamentID:** Ensures that game rankings and prizes are tied to valid tournaments.

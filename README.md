# Valorant Performance Tracker #

CIS 2232 semester project

## Development Team ##

Business Client (BA): Brian <br/>
Lead Developer: Prabin Bhomjan <br/>
Project Manager / QA: Hassan <br/>

## Description ##

The Valorant Performance Tracker is a web application that helps Valorant players keep track of their performance after each match. Valorant is a competitive first-person shooter where players look at statistics such as kills, deaths, assists, damage, Average Combat Score (ACS), and KAST to see how well they performed. Although the game provides statistics after a match, this application allows players to record their own match history and easily compare their performance over time.

The user enters information from a completed Valorant match, including the player's name, the agent played, the map, kills, deaths, assists, total damage dealt, rounds played, and KAST rounds. The application saves this information and uses several of the fields to calculate additional performance statistics: the KDA ratio, a simplified Average Combat Score, and the KAST percentage.

The goal of the application is to give Valorant players a simple way to record their match statistics and view calculated performance information. In the future, the stored match information could also be used to compare results between different agents and maps.

## Project Information ##

Project Title: Valorant Performance Tracker <br/>
Server Port: 8080 (http://localhost:8080) <br/>
Application folder: Project/Valorant_Performance_Tracker_App <br/>
Database script: Project/Valorant_Performance_Tracker_App/src/main/resources/db/mysql/createDatabase.sql <br/>
Java package: ca.hccis.valorant <br/>
Main entity: ValorantMatch (table valorant_match), based on the Match class from Assignment 1 <br/>

## Color ##

Main Color: Valorant Red (#FF4655) <br/>
Secondary Color: To be determined

## Required Fields ##

| Name | Data Type | Description |
|:---|:---:|:---|
| Player Name | String | The player's username or Riot ID |
| Agent | String | The Valorant agent used during the match |
| Map | String | The map where the match was played |
| Kills | Integer | Total number of kills earned during the match |
| Deaths | Integer | Total number of deaths during the match |
| Assists | Integer | Total number of assists earned during the match |
| Damage Dealt | Integer | Total amount of damage dealt during the match |
| Rounds Played | Integer | Total number of rounds played during the match |
| KAST Rounds | Integer | Number of rounds where the player had a kill, assist, survived, or was traded |

Note: the database also carries an auto-generated `id` (primary key) for each record.

## Calculation ##

The application calculates three statistics from the entered fields. They are derived from the stored data and are not stored in the database.

**KDA Ratio**

`KDA = (Kills + Assists) / Deaths`

If a player has zero deaths, the application must handle this separately to prevent division by zero.

**Simplified Average Combat Score (ACS)**

`ACS = ((Kills x 150) + (Assists x 50) + Damage Dealt) / Rounds Played`

This is a simplified calculation for this project and is not intended to reproduce Valorant's official ACS calculation.

**KAST Percentage**

`KAST % = (KAST Rounds / Rounds Played) x 100`

Example: 20 kills, 8 assists, 14 deaths, 3,200 damage, 21 rounds, 16 KAST rounds gives KDA = 2.00, ACS = 314.29, KAST = 76.19%.

## Report Details ##

### Sprint 2 - Player Performance Report ###

For Sprint 2, I am adding a Player Performance Report to the application. The report will allow users to search for a player by entering their name and view the matches recorded for that player.

The report will use JDBC to get the match information from the database. It will also save the report results to a text file so that the user has a copy of the report.

### Report Input ###

The user will enter the following information:

| Name | Data Type | Description |
|:---|:---:|:---|
| Player Name | String | Name of the player whose match records will be displayed |

The player name is required and can have up to 100 characters. The search will ignore uppercase and lowercase differences but must match the full player name.

### Report Output ###

After the user enters the player name, the application will display the matching match records.

The following information will be displayed:

| Name | Description |
|:---|:---|
| Agent | Agent used by the player |
| Map | Map played |
| Kills | Total kills in the match |
| Deaths | Total deaths in the match |
| Assists | Total assists in the match |
| KDA | Calculated KDA ratio |
| ACS | Calculated Average Combat Score |
| KAST % | Calculated KAST percentage |

The report will use the same calculations that are already specified in the Calculation section.

I am also including a bar chart to show the simplified ACS for each match. This will make it easier to compare the player's performance between matches.

If the player does not have any matching records, the application will display a message instead of showing an empty report.

### JDBC ###

For this sprint, I am using JDBC instead of Spring Data JPA to get the report information from the database.

The `PlayerReportDAO` class will handle the database query using JDBC and a PreparedStatement. It will search the `valorant_match` table using the player name entered by the user.

The matching records will be stored in `PlayerReportRow` objects and sent to the controller to display the results.

### Controller and Views ###

The `PlayerReportController` will handle the report input and output.

The report will have two HTML pages:

- `player-input.html` - Allows the user to enter the player name.
- `player-results.html` - Displays the matching records, calculated statistics, and chart.

The controller will get the player name from the input form, call the DAO to get the matching records, and send the results to the HTML page.

### File I/O ###

Along with displaying the report on the screen, the application will also save the results to a text file.

The file will be saved in the following folder:

`C:\cis2232\`

The filename will contain the report name and the current date and time.

Example:

`ValorantPlayerReport20261030153000.txt`

The text file will contain the player's name, date and time the report was generated, and the match statistics.

The `PlayerReportFile` class will handle writing the report to the text file.

If no matching records are found, the application will not create a file.

### Testing ###

After completing the report, I will test the following:

1. Search for a player who exists in the database.
2. Check if the correct match records are displayed.
3. Check if the KDA, ACS, and KAST calculations are correct.
4. Check if the bar chart displays the ACS values.
5. Check if the report is saved as a text file in `C:\cis2232\`.
6. Search for a player who does not exist.
7. Check if the application handles an empty player name.


## CRUD Details ##

### Sprint 3 - CRUD, Spring Data JPA and Validation ###

For Sprint 3, I am completing the CRUD (Create, Read, Update, Delete) functionality for the application. The user will be able to view, add, edit, and delete Valorant matches.

This functionality uses Spring MVC and Spring Data JPA. Validation is also added to make sure the user enters correct information when adding or editing a match.

### CRUD Features ###

The application will have the following features:

| Feature | Description |
|:---|:---|
| List | Displays all matches with the calculated KDA, ACS, and KAST % |
| Search | Allows the user to search the list by player name |
| Add | Allows the user to enter a new match |
| Update | Allows the user to edit an existing match |
| Delete | Allows the user to remove a match |

### Spring Data JPA ###

For this sprint, I am using Spring Data JPA to work with the database.

The `ValorantMatchRepository` interface will handle saving, updating, finding, and deleting records in the `valorant_match` table. It also includes a method to search for matches by player name.

### Controller and Views ###

The `ValorantMatchController` will handle the CRUD actions.

The CRUD functionality will use two HTML pages:

- `list.html` - Displays all matches with the Edit and Delete buttons and the search form.
- `add.html` - Allows the user to add a new match or edit an existing match.

### Validation ###

Validation will be used when the user adds or edits a match. If the information is not valid, the form will be shown again with an error message beside the field.

| Name | Validation Rule |
|:---|:---|
| Player Name | Required, up to 100 characters |
| Agent | Required, up to 50 characters |
| Map | Required, up to 50 characters |
| Kills | Required, cannot be negative |
| Deaths | Required, cannot be negative |
| Assists | Required, cannot be negative |
| Damage Dealt | Required, cannot be negative |
| Rounds Played | Required, must be at least 1 |
| KAST Rounds | Required, cannot be negative |

The application also includes a business rule: KAST Rounds cannot be greater than Rounds Played. This is checked in the `ValorantMatchValidationBO` class.

### Testing ###

After completing this sprint, I will test the following:

1. Check if all matches are displayed in the list.
2. Search for a player by name.
3. Add a new match with valid information.
4. Edit an existing match and check if the changes are saved.
5. Delete a match and check if it is removed from the list.
6. Submit the form with an empty player name, agent, or map.
7. Submit the form with negative values or zero rounds played.
8. Submit the form with KAST Rounds greater than Rounds Played.



## Web Service API Details ##

### Sprint 4 - REST API, Client, GraphQL, Unit Tests, Swagger and OAuth ###

For Sprint 4, I am adding a REST API to the application so that the match data can be accessed by other applications. I am also adding a client application, GraphQL, unit tests, Swagger, and an OAuth secured service.

### REST API ###

Base path: `http://localhost:8080/api/ValorantMatchService/v1/matches`

| Service | Method | Path | Response |
|:---|:---:|:---|:---|
| Get all matches | GET | `/matches` | 200 with the list, 204 if there are no matches |
| Get one match | GET | `/matches/{id}` | 200 with the match, 404 if not found |
| Add a match | POST | `/matches` | 201 with the saved match, 400 if the data is not valid |
| Update a match | PUT | `/matches/{id}` | 200 with the saved match, 400 if not valid, 404 if not found |
| Delete a match | DELETE | `/matches/{id}` | 204 if deleted, 404 if not found |

The add and update services use the same validation rules as Sprint 3, including the business rule that KAST Rounds cannot be greater than Rounds Played. If the data is not valid, a **400 Bad Request** is returned with the list of errors and the match is not saved.

### Client ###

The client is a console application in `Project/console_application_client_which_calls_rest`. It is based on the class example client and calls the REST api using `HttpURLConnection` and Gson.

The menu allows the user to Add (POST), Update (PUT), View (GET) and Delete (DELETE) matches. The web application must be running on port 8080.

### GraphQL ###

GraphQL is set up to view and add matches at `http://localhost:8080/graphiql`.

Example query:

```graphql
query {
  matches {
    matchId
    playerName
    agent
    kills
  }
}
```

Example mutation:

```graphql
mutation {
  createMatch(input: {playerName: "GraphQLPlayer", agent: "Sage", mapName: "Bind",
    kills: 12, deaths: 10, assists: 9, damage: 2100, rounds: 20, kastRounds: 15}) {
    matchId
    playerName
  }
}
```

### Unit Tests ###

The unit tests are in `src/test/java`.

- `ValorantMatchServiceTest` - Tests the REST service with a mocked repository (valid post returns 201, invalid field returns 400, KAST rule returns 400, get one returns 200, get one not found returns 404, delete not found returns 404).
- `ValorantMatchBOTest` - Tests the KDA, ACS and KAST calculations and the KAST validation rule.

### Swagger ###

Swagger is used to view and test the REST api at `http://localhost:8080/swagger-ui.html`.

### OAuth ###

The services under `/apisecure/v1` are secured using OAuth. A Google ID token (JWT) must be sent in the `Authorization: Bearer <token>` header. The token can be obtained from the Google OAuth 2.0 Playground using the Google OAuth2 API v2.

| Service | Method | Path |
|:---|:---:|:---|
| Get all matches (secured) | GET | `/apisecure/v1/matches` |
| Get the logged in user's profile | GET | `/apisecure/v1/user-profile` |

If no token or an invalid token is sent, a **401 Unauthorized** is returned.

### Postman ###

Postman is used to test each service, including invalid data (400), not found (404), and the secured service with and without a token (401 and 200).




## External API Details ##

### Assignment 4 - Valorant API ###

For Assignment 4, I am calling an external API from the application. I am using the Valorant API (https://valorant-api.com), which was approved by the instructor. It is free and does not need an API key.

The API is accessed from the **Game Data** item in the main menu.

### Endpoints Used ###

| Data | Method | URL |
|:---|:---:|:---|
| Agents | GET | `https://valorant-api.com/v1/agents?isPlayableCharacter=true` |
| Weapons | GET | `https://valorant-api.com/v1/weapons` |

### JSON Structure ###

The json returned is more complex than the pirate translator example. It has objects and arrays nested several levels deep:

```
agents:  data[] -> agent -> role { }
                         -> abilities[ ]
                         -> backgroundGradientColors[ ]

weapons: data[] -> weapon -> weaponStats { } -> adsStats { }
                                              -> altShotgunStats { }
                                              -> airBurstStats { }
                                              -> damageRanges[ ]
                          -> shopData { } -> gridPosition { }
                          -> skins[ ] -> chromas[ ]
                                      -> levels[ ]
```

Gson is used to convert the json into Java classes in the `ca.hccis.valorant.entity.api` package. Some values can be null (the melee knife has no stats or shop data), and the application handles this.

### Pages ###

| Page | Description |
|:---|:---|
| Agents | Lists all agents with their role. Can filter by role or search by name. |
| Agent Details | Shows all agent information, the role and each ability. |
| Weapons | Lists all weapons sorted by cost. Can search by name. |
| Weapon Details | Shows shop data, stats, aim down sights, damage by range, skins and a shots-to-kill table. |

When an agent or weapon details page is opened, all of its attributes are also displayed to the console.

### Classes ###

- `ValorantApiController` - Handles the Game Data pages.
- `ValorantApiBO` - Calls the API, converts the json, and does the search, sort and calculations.
- `CisUtilityApi` - Sends the GET request using `java.net.http.HttpClient`.
- `TextUtility` - Cleans up text from the API for display.

### Calculations ###

- **Shots to kill:** `150 / damage per shot`, rounded up, for head, body and legs at each range. For shotguns, the damage is multiplied by the number of pellets.
- **Close range body DPS:** `body damage x pellets x fire rate`.

### Testing ###

`ValorantApiBOTest` tests the json parsing, search, sort and calculations using sample json, so it does not need the internet.



## Code Quality and Final Details ##

### Sprint 5 - Standards, Search, Validation and Final QA ###

This sprint focused on cleaning up the code, adding another search method, adding another business rule, and checking the repository, README and documentation before the final demo.

### Coding Standards ###

The main business controller (`ValorantMatchController`) was updated to follow the course coding standards:

- Javadoc comment for the class and for every method, including `@param`, `@return`, `@author` and `@since`.
- Consistent naming (camelCase for methods and variables, a clear name for each method).
- Consistent formatting and short comments inside the methods to explain the logic.

The repository, validation BO and REST service (`ValorantMatchService`) also have Javadoc on every method.

### Search by Another Field ###

A new Spring Data JPA method was added to `ValorantMatchRepository`. Spring creates the query from the method name.

| Method | Description |
|:---|:---|
| `findByPlayerNameContaining(String name)` | Finds matches where the player name contains the text entered (used by the search box on the list page). |
| `findByAgentContaining(String agent)` | Finds matches where the agent name contains the text entered. |

### Business Validation ###

Business rules are checked in `ValorantMatchValidationBO`. These are not Spring annotations; they compare fields with each other. The `validateMatch()` method runs all of the rules and is used by both the web form (`ValorantMatchController`) and the REST API (`ValorantMatchService`).

| Rule | Message |
|:---|:---|
| KAST Rounds cannot be greater than Rounds Played | KAST rounds can not be greater than rounds played |
| Deaths cannot be greater than Rounds Played | Deaths can not be greater than rounds played (a player can only die once per round) |

If a rule fails on the web form, the add page is shown again with the message. If a rule fails in the REST API, a `400 Bad Request` is returned with the message.

### List and Add Formatting ###

- The list page uses the full page width so all columns, including the Edit and Delete buttons, are visible.
- The list shows the calculated KDA Ratio, ACS and KAST % for each match.
- After saving a match, a message shows the player, agent, map and the calculated statistics.

### Testing ###

1. Add a match with Deaths greater than Rounds Played and check that the error message is shown.
2. Send the same match with Postman to `POST /api/ValorantMatchService/v1/matches` and check that a `400` is returned.
3. Add a match with KAST Rounds greater than Rounds Played and check that the error message is shown.
4. Search by player name on the list page.
5. Run the unit tests (`ValorantMatchBOTest`, `ValorantApiBOTest`, `ValorantMatchServiceTest`) and check that they all pass.
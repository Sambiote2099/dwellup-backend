192.168.0.104
Is CN=punom, OU=dwellup, O=dwellup, L=dhaka, ST=dhaka, C=TW correct?
https://192.168.0.104:8443

./mvnw spring-boot:run
ngrok http https://localhost:8443
https://nonentomologic-roger-feudally.ngrok-free.dev


ngrok installation:
1. install ngrok from microsoft store
2. run this in the cmd "ngrok config add-authtoken 33HH5Rl2ph2ad3cTluBYGJ7Ht0C_7imCsHhyKX8jyuyctcbJm"
3. open two terminals in the realtor-backend
4. in the 1st terminal run "./mvnw spring-boot:run"
5. in the 2nd terminal run "ngrok http https://localhost:8443"
6. finally access the website using "https://nonentomologic-roger-feudally.ngrok-free.dev"

P.S - Don't forget to turn on XAMPP and have the database.sql file imported...

# CrudPark - Integrated with provided DB schema

This project is integrated with your provided SQL schema (see `sql/schema.sql`) and implements:
- MVC in 5 layers: model, dao (jdbc), service, controller, view (Swing)
- Ticket printing with CODE_128 barcode using ZXing; barcode content saved in `tickets.codigo_qr`
- PostgreSQL JDBC connection (configure `src/main/resources/application.properties`)

How to run:
1. Create PostgreSQL DB and user matching application.properties.
2. Run the SQL in `sql/schema.sql`.
3. Build: `mvn clean package`
4. Run: `java -jar target/crudpark-java-1.0-SNAPSHOT.jar`

Notes:
- For quick testing you can set the admin password textually (password_hash in operadores).
- Printing sends PNG to the system default printer; if you don't have a printer, TicketPrinter will also save a PNG in /tmp.


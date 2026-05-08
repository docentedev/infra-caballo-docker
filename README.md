Ejermplo de integracion de MS y BFF

docker compose con BBDD MySql y Postgres

una Para ms-caballo otra para ms-jinete

Java 25 es LTS
Prefiere siempre las versionews LTS mas actuales

- Utilizar migraciones para la creacion de las tablas
- ms-caballo tiene las siguientes entidades
  - Es con MySql
  - Horse: name, description, bornDate, weight
  - Type: Horse tiene un FK a esto que que indica el tipo, como si pura sangre o caballo chileno...
- el ms esta en springboot con java 25, la migracion con flyway, un sql por tabla
- genera ademas dos seed para agregar los tipos y luego los caballos
  
- ms-jinete
  - Springboot con Java 25 tambien
  - Es con postgres
  - Es con migraciones y sed
  - Este ms tiene entidades para Jinetes y el Id del Caballo del otro ms que monta ademas el numero de carrereas ganadas
  - este servicio utiliza el client http para consumir el servicio de caballos

- los ms tienen
  - Controller, Service Interface y Su implementacion, Client interface e implementacion por ejemplo en jinete para consumir Caballo MS, Entity, DTOs con Record, la conexion a la DB solo valida, las creaciones de tabla son solo por Migraciones sql
  - Un Cliente como el de Jinete Ms a Caballo MS se expone al service de Jinete solo a travez del servicio de Caballo en MS Jinete

- MS Caballo por ahora tiene Post para crear Caballo, Get por Id de caballo para obtener el que consulta desde MS Jinete
- Jinete MS: Post para creacion, get para findAll sin el caballo, find by id de Jinete que si trae el caballo, asi que en eso si consume# infra-caballo-docker

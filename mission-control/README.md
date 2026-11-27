# Mission Control — JSP + JPA (Tomcat 11)

A small space mission dashboard: plan missions, assign astronauts, keep a flight
log. Servlets are the controllers, JSP (EL + JSTL, no scriptlets) the views, and
JPA (Hibernate on an in-memory H2 database) the persistence layer.

| URL | Role |
| --- | --- |
| `GET /missions` | dashboard: counts per status, filter, search |
| `POST /missions` | create a mission |
| `GET /missions/view?id=1` | crew and flight log |
| `POST /missions/status`, `/crew`, `/log`, `/delete` | actions on one mission |
| `GET /crew`, `POST /crew` | list and recruit astronauts |

## Build and run

Requires JDK 17+, Maven, Node.js and Tomcat 11.

```bash
npm install && npm run css      # builds css/styles.css (Tailwind)
mvn clean package               # target/mission-control.war
cp target/mission-control.war $CATALINA_HOME/webapps/
```

Open <http://localhost:8080/mission-control/>.

Demo data is created at startup and **lost on restart** (see the comment in
`persistence.xml` to keep it in a file). The generated SQL is printed in the
Tomcat console. Hibernate warns that its built-in connection pool is not meant
for production; that is expected here.

## Where to look

| Concept | File |
| --- | --- |
| Entities and relationships | `model/` |
| Persistence unit | `src/main/resources/META-INF/persistence.xml` |
| `EntityManager` and transactions | `repo/Jpa.java` |
| JPQL, `JOIN FETCH`, dirty checking | `repo/MissionRepository.java` |
| Factory lifecycle and seed data | `web/AppListener.java` |
| Views and tag files | `src/main/webapp/WEB-INF/views/`, `WEB-INF/tags/` |

This is a teaching project: it has no authentication and no CSRF protection.

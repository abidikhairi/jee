# JSP Introduction

A beginner app for the [JSP introduction lecture](../presentation/jsp-intro/).

| URL (under `/jsp-intro/`) | Shows |
| --- | --- |
| `hello.jsp` | comments, scriptlets, expressions |
| `table.jsp` | a loop around HTML |
| `salut.jsp` | a form, EL `param`, escaping with `<c:out>` |
| `profil` | a Servlet forwarding to a JSP in `WEB-INF` |

## Run

From this directory:

```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk
mvn clean package
cp target/jsp-intro.war ../libs/apache-tomcat/webapps/
../libs/apache-tomcat/bin/startup.sh     # skip if Tomcat is already running
```

Then open <http://localhost:8080/jsp-intro/>.

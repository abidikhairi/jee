---
marp: true
theme: default
paginate: true
html: true
size: 16:9
title: "JSP & JPA : des vues propres et des données persistantes"
description: Jakarta Pages (JSP) and Jakarta Persistence (JPA), with the Mission Control example project
---

<style>
:root {
  --navy: #1b1f3b;
  --indigo: #4b3f9e;
  --blue: #2f6fb3;
  --accent: #d94f86;
  --teal: #1f9c8f;
  --ink: #1c2330;
  --muted: #5b6472;
  --line: #dfe4ec;
  --code-bg: #0f172a;
}

section {
  font-family: "Segoe UI", "Helvetica Neue", Arial, sans-serif;
  color: var(--ink);
  background: #ffffff;
  font-size: 24px;
  line-height: 1.34;
  padding: 46px 58px 56px;
  letter-spacing: 0.1px;
}

h1 {
  color: var(--indigo);
  font-size: 38px;
  font-weight: 700;
  margin: 0 0 16px;
  letter-spacing: -0.2px;
}
h2 { color: var(--blue); font-size: 27px; margin: 0 0 10px; }
h3 { color: var(--navy); font-size: 23px; margin: 14px 0 6px; }
p, li { margin: 6px 0; }
li { margin-left: 2px; }
strong { color: var(--navy); }
a { color: var(--blue); }
ul, ol { margin: 8px 0 8px 2px; padding-left: 26px; }

code {
  font-family: "JetBrains Mono", "Fira Code", "Consolas", monospace;
  font-size: 0.9em;
}
pre {
  background: var(--code-bg);
  border-radius: 10px;
  padding: 12px 16px;
  font-size: 16px;
  line-height: 1.35;
  box-shadow: inset 0 0 0 1px #1e293b;
}
pre code { background: transparent; color: #e8eef7; }
:not(pre) > code {
  background: #eef2f8;
  color: #1d3a63;
  border-radius: 5px;
  padding: 1px 6px;
}

table {
  font-size: 19px;
  border-collapse: collapse;
  width: 100%;
  margin: 6px 0;
}
th {
  background: var(--navy);
  color: #fff;
  text-align: left;
  padding: 6px 11px;
  font-weight: 600;
}
td { padding: 5px 11px; border-bottom: 1px solid var(--line); vertical-align: top; }
tr:nth-child(even) td { background: #f6f8fc; }

section::after { color: #9aa4b2; font-size: 15px; right: 30px; bottom: 18px; }

/* Title slide */
section.title {
  background: linear-gradient(135deg, #1b1f3b 0%, #3b2f7a 58%, #b23563 125%);
  color: #ffffff;
  display: flex;
  flex-direction: column;
  justify-content: center;
  padding: 0 76px;
}
section.title h1 { color: #ffffff; font-size: 62px; margin: 0 0 2px; }
section.title .title-sub { color: #d7d3f4; font-size: 28px; font-weight: 500; margin: 0 0 22px; }
section.title .title-tags {
  display: inline-block;
  background: rgba(255,255,255,0.12);
  border: 1px solid rgba(255,255,255,0.28);
  border-radius: 24px;
  padding: 8px 22px;
  font-size: 19px;
  color: #ffffff;
  letter-spacing: 0.3px;
  align-self: flex-start;
}
section.title .title-meta { color: #c9c4e6; font-size: 19px; margin-top: 26px; }
section.title::after { color: rgba(255,255,255,0.55); }

/* Layout helpers */
.cols { display: flex; gap: 30px; align-items: flex-start; }
.cols > div { flex: 1; min-width: 0; }
.col-58 { flex: 0 0 58% !important; }
.col-46 { flex: 0 0 46% !important; }
.col-52 { flex: 0 0 52% !important; }
.col-48 { flex: 0 0 48% !important; }
.col-44 { flex: 0 0 44% !important; }
.col-56 { flex: 0 0 56% !important; }
.col-50 { flex: 0 0 50% !important; }
.col-54 { flex: 0 0 54% !important; }
.col-42 { flex: 0 0 42% !important; }
.caption { color: var(--muted); font-size: 16px; margin-top: 8px; }
.muted { color: var(--muted); font-weight: 400; }

.note {
  background: #fff7ef;
  border-left: 5px solid #e8762c;
  padding: 9px 14px;
  border-radius: 6px;
  font-size: 19px;
  margin-top: 12px;
}

/* Flow diagram */
.flow {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  font-size: 18px;
  margin: 12px 0 18px;
  flex-wrap: wrap;
}
.flow .box {
  background: #f2f6fc;
  border: 1px solid #cdd9ea;
  border-radius: 8px;
  padding: 10px 16px;
  text-align: center;
}
.flow .arrow { color: #e8762c; font-weight: 700; }
.flow.v { flex-direction: column; gap: 4px; margin: 10px 0 14px; }
.flow.v .box { box-sizing: border-box; width: 100%; padding: 9px 12px; }

/* Screenshots */
.shots img {
  width: 100%;
  border: 1px solid var(--line);
  border-radius: 7px;
  box-shadow: 0 6px 16px rgba(20,35,70,0.14);
  display: block;
}
.shots figure { margin: 0 0 12px; }
.shots figcaption { color: var(--muted); font-size: 15px; margin-top: 5px; }

pre code [class^="hljs"] { color: #e8eef7 !important; }
pre code .hljs-comment { color: #8fa3bf !important; }
pre code .hljs-keyword, pre code .hljs-meta { color: #f2a6c8 !important; }
pre code .hljs-string { color: #9be3c8 !important; }

img { image-rendering: -webkit-optimize-contrast; }
</style>

<!-- _class: title -->
<!-- _paginate: false -->

# JSP &amp; JPA

<p class="title-sub">Des vues propres et des données persistantes</p>

<p class="title-tags">Jakarta Pages &nbsp;·&nbsp; EL &nbsp;·&nbsp; JSTL &nbsp;·&nbsp; Entity &nbsp;·&nbsp; EntityManager &nbsp;·&nbsp; JPQL</p>

<p class="title-meta">
Computer Science &mdash; Jakarta EE &nbsp;|&nbsp; Lecture 03<br>
Projet fil rouge : <b>Mission Control</b> &#128640;
</p>

---

# Le point de départ : deux problèmes

<div class="cols">
<div class="col-50">

### 1. Le HTML dans les servlets
```java
out.print("<td>" + escape(name) + "</td>");
```
Illisible, difficile à maintenir.
&rarr; **JSP** (Jakarta Pages 4.0)

### 2. Les données en mémoire
```java
private final List<Post> posts = ...;
```
Perdues au redémarrage ; avec JDBC, beaucoup de code répétitif.
&rarr; **JPA** (Jakarta Persistence 3.2)

</div>
<div class="col-50">

<div class="flow v">
  <div class="box"><b>Navigateur</b></div>
  <div class="arrow">&darr; HTTP</div>
  <div class="box"><b>Servlet</b> &mdash; contrôleur</div>
  <div class="arrow">&darr;</div>
  <div class="box"><b>Repository + JPA</b> &mdash; modèle</div>
  <div class="arrow">puis la servlet fait un <i>forward</i> &darr;</div>
  <div class="box"><b>JSP</b> &mdash; vue</div>
</div>

<div class="note">
La JSP <b>affiche</b>. Elle n'interroge pas la base.
</div>

</div>
</div>

---

# JSP : une page qui devient une Servlet

<div class="flow">
  <div class="box"><code>crew.jsp</code></div>
  <div class="arrow">&rarr; traduction</div>
  <div class="box"><code>crew_jsp.java</code></div>
  <div class="arrow">&rarr; compilation</div>
  <div class="box"><b>Servlet</b></div>
  <div class="arrow">&rarr;</div>
  <div class="box">HTML</div>
</div>

| Élément | Syntaxe | Aujourd'hui |
| --- | --- | --- |
| Directive | `<%@ page %>`, `<%@ taglib %>` | &#9989; |
| **Expression Language** | `${mission.codeName}` | &#9989; |
| **Tags** (JSTL, fichiers `.tag`) | `<c:forEach>`, `<t:layout>` | &#9989; |
| Commentaire JSP (absent du HTML) | `<%-- ... --%>` | &#9989; |
| Scriptlet / expression Java | `<% ... %>`, `<%= ... %>` | &#10060; à éviter |

<p class="caption">Le projet interdit le Java dans les vues : <code>&lt;scripting-invalid&gt;true&lt;/scripting-invalid&gt;</code> dans <code>web.xml</code>.</p>

---

# Expression Language (EL)

<div class="cols">
<div class="col-50">

```jsp
${mission.codeName}      <%-- getCodeName() --%>
${counts['PLANNED']}     <%-- clé d'une Map --%>
${empty mission.crew}    <%-- null ou vide --%>
${s == selected ? 'on' : ''}
${param.q}               <%-- paramètre HTTP --%>
${pageContext.request.contextPath}
```

`${x}` cherche notamment dans les portées :
**page &rarr; request &rarr; session &rarr; application**

</div>
<div class="col-50">

| Objet implicite | Contenu |
| --- | --- |
| `param` | paramètres de la requête |
| `header`, `cookie` | en-têtes, cookies |
| `requestScope` | attributs de la requête |
| `sessionScope` | attributs de session |
| `applicationScope` | attributs globaux |
| `pageContext` | contexte de la page |

<div class="note">
<code>${...}</code> <b>n'échappe pas</b> le HTML ! Pour un texte saisi par un utilisateur : <code>&lt;c:out value="${m.codeName}"/&gt;</code> (anti-<b>XSS</b>).
</div>

</div>
</div>

---

# JSTL : la logique d'affichage

```jsp
<%@ taglib prefix="c"  uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<c:choose>
  <c:when test="${empty missions}"><p>No mission matches your search.</p></c:when>
  <c:otherwise>
    <c:forEach var="m" items="${missions}">
      <c:url var="link" value="/missions/view"><c:param name="id" value="${m.id}"/></c:url>
      <a href="${link}"><c:out value="${m.codeName}"/></a>  (${fn:length(m.crew)})
    </c:forEach>
  </c:otherwise>
</c:choose>
```

| `<c:if>` | `<c:choose>` | `<c:forEach>` | `<c:set>` | `<c:url>` | `<c:out>` |
| --- | --- | --- | --- | --- | --- |
| condition | si / sinon | boucle | variable | context path | échappement |

<p class="caption">Tomcat n'inclut pas JSTL : on ajoute l'API et une implémentation dans le <code>pom.xml</code>.</p>

---

# Réutiliser : les fichiers tag

<div class="cols">
<div class="col-52">

`WEB-INF/tags/layout.tag`

```jsp
<%@ attribute name="title" required="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title><c:out value="${title}"/></title></head>
<body>
  <nav>...</nav>
  <jsp:doBody/>
</body>
</html>
```

</div>
<div class="col-48">

Dans une vue :

```jsp
<%@ taglib prefix="t"
    tagdir="/WEB-INF/tags" %>
<t:layout title="Crew">
  <h1>Our astronauts</h1>
</t:layout>
```

La servlet prépare, puis délègue :

```java
req.setAttribute("astronauts", list);
req.getRequestDispatcher(
    "/WEB-INF/views/crew.jsp")
   .forward(req, resp);
```

<p class="caption">Sous <code>WEB-INF</code>, la vue n'est pas accessible par URL.</p>

</div>
</div>

---

# JPA : le mapping objet-relationnel

<div class="cols">
<div class="col-50">

- **JPA** = la spécification (`jakarta.persistence`).
- **Hibernate**, EclipseLink = des implémentations.
- Une `@Entity` &harr; une table ; un objet &harr; une ligne *(cas simple)*.

| Annotation | Rôle |
| --- | --- |
| `@Entity`, `@Table` | classe persistante |
| `@Id`, `@GeneratedValue` | clé primaire |
| `@Column` | colonne et contraintes |
| `@Enumerated(STRING)` | enum en texte |
| `@Version` | verrou optimiste |

</div>
<div class="col-50">

```java
@Entity
@Table(name = "mission")
public class Mission {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    @Column(name = "code_name",
            nullable = false, unique = true)
    private String codeName;

    @Enumerated(EnumType.STRING) // pas ORDINAL
    private MissionStatus status;

    @Version
    private long version;

    protected Mission() { } // exigé par JPA
}
```

</div>
</div>

---

# Les relations

<div class="flow">
  <div class="box"><code>Astronaut</code></div>
  <div class="arrow">* &mdash; *</div>
  <div class="box"><code>Mission</code></div>
  <div class="arrow">1 &mdash; *</div>
  <div class="box"><code>LogEntry</code></div>
</div>

```java
// Mission : côté propriétaire du ManyToMany
@ManyToMany
@JoinTable(name = "mission_crew",
        joinColumns = @JoinColumn(name = "mission_id"),
        inverseJoinColumns = @JoinColumn(name = "astronaut_id"))
private Set<Astronaut> crew = new LinkedHashSet<>();

@OneToMany(mappedBy = "mission", cascade = CascadeType.ALL, orphanRemoval = true)
private List<LogEntry> log = new ArrayList<>();

// LogEntry : détient la clé étrangère
@ManyToOne(fetch = FetchType.LAZY, optional = false)
private Mission mission;

// Astronaut : côté inverse
@ManyToMany(mappedBy = "crew")
private Set<Mission> missions = new HashSet<>();
```

<p class="caption">Par défaut : <code>@ManyToOne</code> / <code>@OneToOne</code> = <b>EAGER</b> ; <code>@OneToMany</code> / <code>@ManyToMany</code> = <b>LAZY</b>.</p>

---

# Configuration &amp; EntityManager

<div class="cols">
<div class="col-50">

`META-INF/persistence.xml`

```xml
<persistence-unit name="missionPU"
    transaction-type="RESOURCE_LOCAL">
  <class>...model.Mission</class>
  <properties>
    <property
      name="jakarta.persistence.jdbc.url"
      value="jdbc:h2:mem:mission;..."/>
  </properties>
</persistence-unit>
```

<div class="note">
Tomcat n'est pas un serveur Jakarta EE complet : ni JPA ni JTA. On embarque <b>Hibernate</b> et l'application gère ses transactions.
</div>

</div>
<div class="col-50">

| Objet | Combien ? | Thread-safe |
| --- | --- | --- |
| `EntityManagerFactory` | **1 par application** | oui |
| `EntityManager` | **1 par unité de travail** | **non** |

```java
// ServletContextListener
factory = Persistence
    .createEntityManagerFactory("missionPU");

// lecture
try (var em = factory.createEntityManager()) {
    return em.find(Mission.class, id);
}

// écriture (JPA 3.2) : commit ou rollback
factory.runInTransaction(
    em -> em.persist(mission));
```

</div>
</div>

---

# Cycle de vie d'une entité

<div class="flow">
  <div class="box"><b>New</b><br><code>new Mission()</code></div>
  <div class="arrow">&rarr; persist</div>
  <div class="box"><b>Managed</b><br>suivie par l'EM</div>
  <div class="arrow">&rarr; close / detach</div>
  <div class="box"><b>Detached</b></div>
</div>

| Opération | Effet |
| --- | --- |
| `persist(e)` | new &rarr; managed (INSERT) |
| `find(Mission.class, id)` | renvoie une entité managed, ou `null` |
| `remove(e)` | managed &rarr; removed (DELETE) |
| `merge(e)` | copie l'état d'un objet détaché dans une instance managed, qu'elle renvoie |

**Dirty checking** : modifier une entité *managed* suffit, le `UPDATE` part au commit.

```java
factory.runInTransaction(em -> {
    Mission m = em.find(Mission.class, id);
    m.setStatus(MissionStatus.IN_FLIGHT);     // aucun "update()" à appeler
});
```

---

# JPQL : requêtes sur les objets

<div class="cols">
<div class="col-50">

On interroge des **entités** et des **champs**, pas des tables.

```java
em.createQuery(
    "SELECT m FROM Mission m " +
    "WHERE m.status = :status " +
    "ORDER BY m.launchDate DESC",
    Mission.class)
  .setParameter("status", status)
  .getResultList();
```

<div class="note">
Toujours des <b>paramètres</b>. Jamais de concaténation d'une saisie utilisateur (<b>injection</b>).
</div>

</div>
<div class="col-50">

Requête nommée + agrégation :

```java
@NamedQuery(
  name = "Mission.countByStatus",
  query = "SELECT m.status, COUNT(m) "
        + "FROM Mission m "
        + "GROUP BY m.status")
```

```java
em.createNamedQuery(
      "Mission.countByStatus",
      Object[].class)
  .getResultList();
```

<p class="caption">Ce sont les compteurs du tableau de bord.</p>

</div>
</div>

---

# Les deux pièges : LAZY et N+1

<div class="cols">
<div class="col-50">

### `LazyInitializationException`
La JSP lit `m.crew`, pas encore chargé, alors que l'`EntityManager` est **fermé**.

### Problème **N+1**
1 requête pour les missions, puis **1 par mission** pour son équipage.

</div>
<div class="col-50">

### Charger ce que la vue affiche

Pour une liste :

```java
"SELECT DISTINCT m FROM Mission m "
+ "LEFT JOIN FETCH m.crew"
```

Pour une seule entité :

```java
mission.getCrew().size();  // EM ouvert
mission.getLog().size();
```

</div>
</div>

<div class="note">
Avec <code>hibernate.show_sql</code>, <b>comptez les requêtes</b> dans la console de Tomcat. Passer tout en EAGER ne résout pas le problème.
</div>

---

# Projet : Mission Control &#128640;

<div class="cols">
<div class="col-46">

| Requête | Action |
| --- | --- |
| `GET /missions` | tableau de bord |
| `POST /missions` | créer |
| `GET /missions/view` | détail |
| `POST /missions/status` | statut |
| `POST /missions/crew` | affecter |
| `POST /missions/log` | noter |
| `POST /missions/delete` | supprimer |
| `GET`, `POST /crew` | astronautes |

<p class="caption">Les <code>POST</code> du formulaire suivent Post/Redirect/Get.</p>

</div>
<div class="col-54 shots">

![](images/missions.png)

</div>
</div>

---

# Mission Control : détail et équipage

<div class="cols shots">
<div class="col-50">
<figure><img src="images/mission.png" alt="Mission detail page"><figcaption>Une mission : statut, équipage, journal de vol</figcaption></figure>
</div>
<div class="col-50">
<figure><img src="images/crew.png" alt="Crew page"><figcaption>L'équipage et ses missions, chargés avec JOIN FETCH</figcaption></figure>
</div>
</div>

```bash
cd mission-control
npm install && npm run css       # Tailwind
mvn clean package                # target/mission-control.war  ->  $CATALINA_HOME/webapps/
```

---

# À retenir &amp; exercices

<div class="cols">
<div class="col-46">

1. **Servlet** = contrôleur, **JSP** = vue, **JPA** = persistance.
2. EL + JSTL, **pas de Java** dans les JSP.
3. `<c:out>` pour les saisies utilisateur.
4. Une **factory** par application, un **EntityManager** par unité de travail.
5. Toute écriture dans une **transaction**.
6. Surveiller **LAZY** et **N+1**.

<p class="caption">Spécifications : <a href="https://jakarta.ee/specifications/pages/4.0/">Pages 4.0</a> · <a href="https://jakarta.ee/specifications/persistence/3.2/">Persistence 3.2</a> · <a href="https://jakarta.ee/specifications/tags/3.0/">Tags 3.0</a></p>

</div>
<div class="col-54">

<h3>Exercices</h3>

1. **Retirer** un astronaute d'une mission.
2. Créer la page détail d'un astronaute.
3. Interdire d'affecter un astronaute à **deux missions en vol**.
4. Paginer la liste (`setFirstResult`, `setMaxResults`).
5. Deux créations simultanées du même nom : que se passe-t-il ? Gérer l'erreur.
6. Envoyer `version` dans le formulaire de statut pour détecter les modifications concurrentes.
7. Ajouter une protection **CSRF** avec un `Filter`.

</div>
</div>

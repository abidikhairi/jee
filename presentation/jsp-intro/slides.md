---
marp: true
theme: default
paginate: true
html: true
size: 16:9
title: "Introduction aux JSP"
description: Une première découverte de Jakarta Pages (JSP)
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

# Introduction aux JSP

<p class="title-sub">Votre première page web dynamique avec Java</p>

<p class="title-tags">Jakarta Pages &nbsp;·&nbsp; Scriptlets &nbsp;·&nbsp; EL &nbsp;·&nbsp; MVC</p>

<p class="title-meta">Computer Science &mdash; Jakarta EE</p>

---

# Pourquoi les JSP ?

<div class="cols">
<div class="col-50">

### Dans une Servlet : du HTML dans du Java
```java
out.println("<html><body>");
out.println("<h1>Bonjour " + nom + "</h1>");
out.println("</body></html>");
```
Difficile à lire et à modifier.

</div>
<div class="col-50">

### Dans une JSP : du Java dans du HTML
```jsp
<html><body>
  <h1>Bonjour ${nom}</h1>
</body></html>
```
La page ressemble au résultat.

</div>
</div>

<div class="note">Une <b>JSP</b> (Jakarta Pages) est un fichier <code>.jsp</code> : du HTML avec des parties <b>dynamiques</b>.</div>

---

# Comment ça marche ?

<div class="flow">
  <div class="box"><code>hello.jsp</code></div>
  <div class="arrow">&rarr; traduction</div>
  <div class="box"><code>hello_jsp.java</code></div>
  <div class="arrow">&rarr; compilation</div>
  <div class="box"><b>Servlet</b></div>
  <div class="arrow">&rarr; exécution</div>
  <div class="box">HTML</div>
</div>

- **Tomcat** fait la traduction et la compilation, en général à la **première visite**.
- Le Java s'exécute **sur le serveur**.
- Le navigateur reçoit **seulement le résultat** : il ne voit jamais le code Java.

<div class="note">Une JSP <b>est</b> une Servlet, écrite pour vous par le conteneur.</div>

---

# Ma première JSP

```jsp
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.time.LocalTime" %>

<%-- Commentaire JSP : il n'est PAS envoyé au navigateur --%>
<h1>Bonjour !</h1>

<%  // Scriptlet : du code Java
    LocalTime maintenant = LocalTime.now().withNano(0);
%>

<p>Il est <%= maintenant %>.</p>
<p>2 + 3 = <%= 2 + 3 %></p>
```

**À tester :** `/jsp-intro/hello.jsp`, rechargez la page, puis affichez le code source.

---

# Les éléments de base

| Élément | Syntaxe | Rôle |
| --- | --- | --- |
| Directive | `<%@ page ... %>` | configurer la page (encodage, imports) |
| Scriptlet | `<% ... %>` | exécuter du code Java |
| Expression | `<%= ... %>` | afficher une valeur (**sans** `;`) |
| Commentaire | `<%-- ... --%>` | note invisible dans le navigateur |
| EL | `${ ... }` | lire et afficher une donnée simplement |

---

# Répéter du HTML : une boucle

```jsp
<ul>
  <% for (int i = 1; i <= 10; i++) { %>
    <li>7 &times; <%= i %> = <%= 7 * i %></li>
  <% } %>
</ul>
```

- L'accolade `{` ouvre dans un scriptlet, `}` ferme dans un autre.
- Le HTML placé entre les deux est **répété** 10 fois.

<div class="note">Les scriptlets aident à <b>comprendre</b>. Dans un vrai projet, on préfère l'<b>EL</b> et la <b>JSTL</b>.</div>

---

# Lire un formulaire

```jsp
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<form method="get" action="salut.jsp">
  <input name="nom">
  <button>Envoyer</button>
</form>

<h1>Salut, <c:out value="${param.nom}"/> !</h1>
```

- `salut.jsp?nom=Sami` &rarr; `${param.nom}` vaut `Sami`.

<div class="note">
Ne jamais afficher une saisie avec <code>&lt;%= ... %&gt;</code> ou <code>${...}</code> seul : risque <b>XSS</b>. <code>&lt;c:out&gt;</code> (JSTL, ajoutée dans le <code>pom.xml</code>) échappe le HTML.
</div>

---

# Servlet + JSP : chacun son rôle (MVC)

<div class="cols">
<div class="col-52">

**La Servlet** prépare les données

```java
request.setAttribute("prenom", "Amina");
request.setAttribute("age", 21);
request.getRequestDispatcher(
    "/WEB-INF/views/profil.jsp")
    .forward(request, response);
```

</div>
<div class="col-48">

**La JSP** les affiche

```jsp
<h1>Profil de ${prenom}</h1>
<p>Âge : ${age} ans</p>
<p>${age >= 18 ? "Majeur" : "Mineur"}</p>
```

</div>
</div>

- On visite `/jsp-intro/profil`, pas la JSP.
- Une page sous `WEB-INF` n'est **pas accessible** directement par URL.

---

# À vous de jouer

1. Dans `hello.jsp`, affichez la date du jour (`java.time.LocalDate`).
2. Modifiez `table.jsp` pour lire le nombre dans l'URL : `table.jsp?n=9`. Indice : `Integer.parseInt(request.getParameter("n"))`, avec 7 par défaut si `n` est absent.
3. Dans `salut.jsp`, ajoutez un champ **ville** et affichez-le.
4. Ajoutez un attribut `filiere` dans `ProfilServlet` et affichez-le dans `profil.jsp`.

---

# À retenir

- Une **JSP** = du HTML + des parties dynamiques, exécutée **sur le serveur**.
- Elle est **traduite en Servlet** par Tomcat.
- `<% %>` exécute, `<%= %>` affiche, `${ }` lit une donnée.
- Bonne pratique : **Servlet = logique**, **JSP = affichage**.

**Prochaine étape :** EL et JSTL en détail, pour des pages sans Java.

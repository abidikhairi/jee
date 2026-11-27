<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout title="Crew">

  <section class="grid gap-4 md:grid-cols-3">
    <c:forEach var="a" items="${astronauts}">
      <article class="card">
        <h2 class="font-semibold text-white"><c:out value="${a.name}"/></h2>
        <p class="text-sm text-slate-400"><c:out value="${a.specialty}"/></p>
        <p class="mt-3 text-xs text-slate-500">${fn:length(a.missions)} mission(s)</p>
        <ul class="mt-1 text-sm">
          <c:forEach var="m" items="${a.missions}">
            <li><a class="text-sky-400 hover:underline" href="<c:url value='/missions/view'><c:param name='id' value='${m.id}'/></c:url>"><c:out value="${m.codeName}"/></a></li>
          </c:forEach>
        </ul>
      </article>
    </c:forEach>
  </section>

  <section class="card">
    <h2 class="mb-4 text-lg font-semibold text-white">Recruit an astronaut</h2>
    <form class="grid gap-3 md:grid-cols-3" method="post" action="<c:url value='/crew'/>">
      <input class="field" name="name" placeholder="Full name" maxlength="60" required>
      <input class="field" name="specialty" placeholder="Specialty" maxlength="40" required>
      <button class="btn" type="submit">Recruit</button>
    </form>
  </section>

</t:layout>

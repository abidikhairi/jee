<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout title="${mission.codeName}">

  <section class="card flex flex-wrap items-center gap-4">
    <div class="mr-auto">
      <h1 class="text-2xl font-bold text-white"><c:out value="${mission.codeName}"/></h1>
      <p class="text-slate-400"><c:out value="${mission.destination}"/> · launch ${mission.launchDate}</p>
    </div>
    <t:badge status="${mission.status}"/>
    <form class="flex gap-2" method="post" action="<c:url value='/missions/status'/>">
      <input type="hidden" name="id" value="${mission.id}">
      <select class="field" name="status" aria-label="Status">
        <c:forEach var="s" items="${statuses}">
          <option value="${s.name()}" ${s == mission.status ? 'selected' : ''}>${s.label}</option>
        </c:forEach>
      </select>
      <button class="btn" type="submit">Update</button>
    </form>
  </section>

  <div class="grid gap-6 md:grid-cols-3">
    <section class="card">
      <h2 class="mb-3 text-lg font-semibold text-white">Crew</h2>
      <ul class="space-y-2">
        <c:forEach var="a" items="${mission.crew}">
          <li><c:out value="${a.name}"/><span class="block text-xs text-slate-400"><c:out value="${a.specialty}"/></span></li>
        </c:forEach>
        <c:if test="${empty mission.crew}"><li class="text-slate-400">No astronaut assigned.</li></c:if>
      </ul>
      <c:if test="${not empty available}">
        <form class="mt-4 flex gap-2" method="post" action="<c:url value='/missions/crew'/>">
          <input type="hidden" name="id" value="${mission.id}">
          <select class="field min-w-0 flex-1" name="astronautId" aria-label="Astronaut">
            <c:forEach var="a" items="${available}">
              <option value="${a.id}"><c:out value="${a.name}"/></option>
            </c:forEach>
          </select>
          <button class="btn" type="submit">Assign</button>
        </form>
      </c:if>
    </section>

    <section class="card md:col-span-2">
      <h2 class="mb-3 text-lg font-semibold text-white">Flight log</h2>
      <form class="mb-4 flex gap-2" method="post" action="<c:url value='/missions/log'/>">
        <input type="hidden" name="id" value="${mission.id}">
        <input class="field flex-1" name="message" placeholder="New log entry" maxlength="280" required>
        <button class="btn" type="submit">Add</button>
      </form>
      <ol class="space-y-3">
        <c:forEach var="entry" items="${mission.log}">
          <li class="border-l-2 border-sky-600 pl-3">
            <p><c:out value="${entry.message}"/></p>
            <p class="text-xs text-slate-500">${entry.time}</p>
          </li>
        </c:forEach>
      </ol>
    </section>
  </div>

  <form method="post" action="<c:url value='/missions/delete'/>">
    <input type="hidden" name="id" value="${mission.id}">
    <button class="btn-danger" type="submit">Delete mission</button>
  </form>

</t:layout>

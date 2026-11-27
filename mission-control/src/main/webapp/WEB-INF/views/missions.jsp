<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout title="Missions">

  <section class="grid grid-cols-2 gap-4 md:grid-cols-4">
    <c:forEach var="s" items="${statuses}">
      <a class="card hover:border-sky-500 ${s == selected ? 'border-sky-500' : ''}"
         href="<c:url value='/missions'><c:param name='status' value='${s.name()}'/></c:url>">
        <p class="text-3xl font-bold text-white">${counts[s.name()]}</p>
        <p class="text-sm text-slate-400">${s.label}</p>
      </a>
    </c:forEach>
  </section>

  <form class="flex gap-3" method="get" action="<c:url value='/missions'/>">
    <c:if test="${not empty selected}">
      <input type="hidden" name="status" value="${selected.name()}">
    </c:if>
    <input class="field flex-1" type="search" name="q" placeholder="Search a code name or destination"
           value="<c:out value='${param.q}'/>">
    <button class="btn" type="submit">Search</button>
    <a class="btn-ghost" href="<c:url value='/missions'/>">Reset</a>
  </form>

  <section class="card overflow-x-auto">
    <c:choose>
      <c:when test="${empty missions}">
        <p class="text-slate-400">No mission matches your search.</p>
      </c:when>
      <c:otherwise>
        <table class="w-full text-left text-sm">
          <thead class="text-slate-400">
            <tr><th class="pb-3">Code name</th><th class="pb-3">Destination</th><th class="pb-3">Launch</th>
                <th class="pb-3">Crew</th><th class="pb-3">Status</th></tr>
          </thead>
          <tbody>
            <c:forEach var="m" items="${missions}">
              <tr class="border-t border-slate-800">
                <td class="py-3 font-semibold">
                  <a class="text-sky-400 hover:underline" href="<c:url value='/missions/view'><c:param name='id' value='${m.id}'/></c:url>"><c:out value="${m.codeName}"/></a>
                </td>
                <td><c:out value="${m.destination}"/></td>
                <td>${m.launchDate}</td>
                <td>${fn:length(m.crew)}</td>
                <td><t:badge status="${m.status}"/></td>
              </tr>
            </c:forEach>
          </tbody>
        </table>
      </c:otherwise>
    </c:choose>
  </section>

  <section class="card">
    <h2 class="mb-4 text-lg font-semibold text-white">Plan a new mission</h2>
    <form class="grid gap-3 md:grid-cols-4" method="post" action="<c:url value='/missions'/>">
      <input class="field" name="codeName" placeholder="Code name" maxlength="40" required>
      <input class="field" name="destination" placeholder="Destination" maxlength="60" required>
      <input class="field" type="date" name="launchDate" required>
      <button class="btn" type="submit">Create</button>
    </form>
  </section>

</t:layout>

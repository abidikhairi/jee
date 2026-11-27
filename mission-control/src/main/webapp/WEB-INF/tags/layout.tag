<%-- Shared page shell: used by every view as <t:layout title="..."> ... </t:layout> --%>
<%@ tag pageEncoding="UTF-8" trimDirectiveWhitespaces="true" %>
<%@ attribute name="title" required="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title><c:out value="${title}"/> · Mission Control</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body class="min-h-screen bg-slate-950 font-sans text-slate-200 antialiased">
  <header class="border-b border-slate-800 bg-slate-900">
    <nav class="mx-auto flex max-w-5xl items-center gap-6 px-6 py-4">
      <a class="mr-auto text-lg font-bold tracking-wide text-white" href="<c:url value='/missions'/>">&#128640; Mission Control</a>
      <a class="text-sm text-slate-300 hover:text-white" href="<c:url value='/missions'/>">Missions</a>
      <a class="text-sm text-slate-300 hover:text-white" href="<c:url value='/crew'/>">Crew</a>
    </nav>
  </header>
  <main class="mx-auto max-w-5xl space-y-6 px-6 py-8">
    <c:if test="${not empty error}">
      <p class="alert"><c:out value="${error}"/></p>
    </c:if>
    <jsp:doBody/>
  </main>
</body>
</html>

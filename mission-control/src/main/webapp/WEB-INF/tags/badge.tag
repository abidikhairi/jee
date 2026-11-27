<%@ tag pageEncoding="UTF-8" trimDirectiveWhitespaces="true" %>
<%@ attribute name="status" required="true" type="com.example.mission.model.MissionStatus" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:choose>
  <c:when test="${status.name() == 'IN_FLIGHT'}"><c:set var="color" value="badge-flight"/></c:when>
  <c:when test="${status.name() == 'COMPLETED'}"><c:set var="color" value="badge-done"/></c:when>
  <c:when test="${status.name() == 'ABORTED'}"><c:set var="color" value="badge-aborted"/></c:when>
  <c:otherwise><c:set var="color" value="badge-planned"/></c:otherwise>
</c:choose>
<span class="badge ${color}">${status.label}</span>

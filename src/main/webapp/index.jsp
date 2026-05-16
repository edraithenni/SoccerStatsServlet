<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:if test="${empty pageInitialized}">
    <c:redirect url="/stats"/>
</c:if>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Team Match Statistics</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/dark.css">
</head>
<body>
<div class="page">
    <div class="title">Team Match Statistics</div>

    <form method="get" action="${pageContext.request.contextPath}/stats" class="toolbar">
        <input type="hidden" name="action" value="load">
        <select name="team">
            <option value="">Team</option>
            <c:forEach var="teamItem" items="${teams}">
                <option value="${teamItem}" <c:if test="${teamItem eq selectedTeam}">selected</c:if>>${teamItem}</option>
            </c:forEach>
        </select>

        <input type="date" name="start" value="${selectedStart}">
        <input type="date" name="end" value="${selectedEnd}">

        <button type="submit">Load</button>
        <a class="button-link" href="${pageContext.request.contextPath}/stats?action=addform">Add match</a>
    </form>

    <div class="status"><c:out value="${statusMessage}"/></div>

    <table>
        <thead>
        <tr>
            <th>Date</th>
            <th>Opponent</th>
            <th>Score</th>
            <th>Result</th>
            <th>Shots</th>
            <th>Shots on target</th>
            <th>Possession</th>
            <th>Season</th>
            <th>Options</th>
        </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${empty stats}">
                <tr>
                    <td colspan="9">No data</td>
                </tr>
            </c:when>
            <c:otherwise>
                <c:forEach var="item" items="${stats}">
                    <tr>
                        <td>${item.matchDate}</td>
                        <td>${item.opponentName}</td>
                        <td>${item.homeScore}:${item.awayScore}</td>
                        <td>
                            <c:choose>
                                <c:when test="${item.win}">won</c:when>
                                <c:otherwise>lost</c:otherwise>
                            </c:choose>
                        </td>
                        <td>${item.shots}</td>
                        <td>${item.shotsOnTarget}</td>
                        <td>${item.possessionPercent}</td>
                        <td>${item.competitionName} ${item.seasonYearStart}/${item.seasonYearEnd}</td>
                        <td class="options-cell">
                            <a class="button-link"
                               href="${pageContext.request.contextPath}/stats?action=editform&id=${item.matchId}">
                                Edit
                            </a>
                            <form method="post" action="${pageContext.request.contextPath}/stats"
                                  style="display:inline"
                                  onsubmit="return confirm('Delete this match?')">
                                <input type="hidden" name="action" value="deletematch">
                                <input type="hidden" name="matchId" value="${item.matchId}">
                                <button type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>
</div>
</body>
</html>

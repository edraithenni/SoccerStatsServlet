<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="editMode" value="${not empty param.id}" />
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${editMode ? 'Edit Match' : 'Add Match'}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/dark.css">
</head>
<body>
<div class="page form-page">
    <div class="title">${editMode ? 'Edit Match' : 'Add Match'}</div>

    <form method="post" action="${pageContext.request.contextPath}/stats" class="match-form">
        <input type="hidden" name="action" value="${editMode ? 'editmatch' : 'addmatch'}">
        <c:if test="${editMode}">
            <input type="hidden" name="matchId" value="${param.id}">
        </c:if>
        <div class="form-grid">
            <label for="seasonId">Season</label>
            <select id="seasonId" name="seasonId" required>
                <option value="">Season</option>
                <c:forEach var="season" items="${seasons}">
                    <option value="${season.id}"
                        ${season.id == editData.seasonId ? 'selected' : ''}>
                            ${season.label}
                    </option>
                </c:forEach>
            </select>

            <label for="matchDate">Match date</label>
            <input id="matchDate" type="date" name="matchDate"
                   value="${editData.matchDate}" required>

            <label for="stadium">Stadium</label>
            <input id="stadium" type="text" name="stadium"
                   value="${editData.stadium}" placeholder="Stadium" required>

            <label for="homeTeamId">Home team</label>
            <select id="homeTeamId" name="homeTeamId" required>
                <option value="">Home team</option>
                <c:forEach var="teamItem" items="${teams}">
                    <option value="${teamItem}"
                        ${teamItem == editData.homeTeamName ? 'selected' : ''}>
                            ${teamItem}
                    </option>
                </c:forEach>
            </select>

            <label for="awayTeamId">Away team</label>
            <select id="awayTeamId" name="awayTeamId" required>
                <option value="">Away team</option>
                <c:forEach var="teamItem" items="${teams}">
                    <option value="${teamItem}"
                        ${teamItem == editData.awayTeamName ? 'selected' : ''}>
                            ${teamItem}
                    </option>
                </c:forEach>
            </select>

            <label for="homeScore">Home score</label>
            <input id="homeScore" type="number" name="homeScore"
                   value="${editData.homeScore}" placeholder="Home score" required>

            <label for="awayScore">Away score</label>
            <input id="awayScore" type="number" name="awayScore"
                   value="${editData.awayScore}" placeholder="Away score" required>

            <div class="section-label">Home stats</div>
            <div></div>

            <label for="homePossession">Possession %</label>
            <input id="homePossession" type="text" name="homePossession"
                   value="${editData.homeStats.possessionPercent}" placeholder="Possession %" required>

            <label for="homeShots">Shots</label>
            <input id="homeShots" type="number" name="homeShots"
                   value="${editData.homeStats.shots}" placeholder="Shots" required>

            <label for="homeShotsOnTarget">Shots on target</label>
            <input id="homeShotsOnTarget" type="number" name="homeShotsOnTarget"
                   value="${editData.homeStats.shotsOnTarget}" placeholder="Shots on target" required>

            <label for="homeCorners">Corners</label>
            <input id="homeCorners" type="number" name="homeCorners"
                   value="${editData.homeStats.corners}" placeholder="Corners" required>

            <label for="homeFouls">Fouls</label>
            <input id="homeFouls" type="number" name="homeFouls"
                   value="${editData.homeStats.fouls}" placeholder="Fouls" required>

            <label for="homeYellowCards">Yellow cards</label>
            <input id="homeYellowCards" type="number" name="homeYellowCards"
                   value="${editData.homeStats.yellowCards}" placeholder="Yellow cards" required>

            <label for="homeRedCards">Red cards</label>
            <input id="homeRedCards" type="number" name="homeRedCards"
                   value="${editData.homeStats.redCards}" placeholder="Red cards" required>

            <div class="section-label">Away stats</div>
            <div></div>

            <label for="awayPossession">Possession %</label>
            <input id="awayPossession" type="text" name="awayPossession"
                   value="${editData.awayStats.possessionPercent}" placeholder="Possession %" required>

            <label for="awayShots">Shots</label>
            <input id="awayShots" type="number" name="awayShots"
                   value="${editData.awayStats.shots}" placeholder="Shots" required>

            <label for="awayShotsOnTarget">Shots on target</label>
            <input id="awayShotsOnTarget" type="number" name="awayShotsOnTarget"
                   value="${editData.awayStats.shotsOnTarget}" placeholder="Shots on target" required>

            <label for="awayCorners">Corners</label>
            <input id="awayCorners" type="number" name="awayCorners"
                   value="${editData.awayStats.corners}" placeholder="Corners" required>

            <label for="awayFouls">Fouls</label>
            <input id="awayFouls" type="number" name="awayFouls"
                   value="${editData.awayStats.fouls}" placeholder="Fouls" required>

            <label for="awayYellowCards">Yellow cards</label>
            <input id="awayYellowCards" type="number" name="awayYellowCards"
                   value="${editData.awayStats.yellowCards}" placeholder="Yellow cards" required>

            <label for="awayRedCards">Red cards</label>
            <input id="awayRedCards" type="number" name="awayRedCards"
                   value="${editData.awayStats.redCards}" placeholder="Red cards" required>
        </div>

        <div class="status"></div>

        <div class="toolbar">
            <button type="submit">${editMode ? 'Save' : 'Add'}</button>
            <a class="button-link" href="${pageContext.request.contextPath}/stats">Cancel</a>
        </div>
    </form>
</div>
</body>
</html>
package org.example.lab9;

import java.math.BigDecimal;
import java.io.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import DTO.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import service.StatsService;

@WebServlet("/stats")
public class StatsServlet extends HttpServlet {
    private StatsService statsService;

    @Override
    public void init() {
        statsService = new StatsService();
    }

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp)  throws ServletException, IOException {
        String action = req.getParameter("action");

        HttpSession session = req.getSession();
        SearchState search = (SearchState) session.getAttribute("searchState");
        if (search == null) {
            search = new SearchState();
            session.setAttribute("searchState", search);
        }

        req.setAttribute("pageInitialized", true);
        req.setAttribute("teams", statsService.getAllTeamNames());

        if ("addform".equals(action) || "editform".equals(action)) {
            req.setAttribute("seasons", statsService.getSeasonOptions());
            if ("editform".equals(action)) {
                String idParam = req.getParameter("id");
                if (idParam != null) {
                    statsService.getMatchEditData(Integer.parseInt(idParam))
                            .ifPresent(data -> req.setAttribute("editData", data));
                }
            }
            req.getRequestDispatcher("/add_match.jsp").forward(req, resp);
            return;
        }

        if ("load".equals(action)) {
            search.setTeam(req.getParameter("team"));
            search.setStart(req.getParameter("start"));
            search.setEnd(req.getParameter("end"));
        }
        req.setAttribute("selectedTeam", search.getTeam());
        req.setAttribute("selectedStart", search.getStart());
        req.setAttribute("selectedEnd", search.getEnd());

        if (search.isComplete()) {
            LocalDate start = LocalDate.parse(search.getStart());
            LocalDate end = LocalDate.parse(search.getEnd());
            if (!end.isBefore(start)) {
                List<TeamMatchStatsView> stats =
                        statsService.getTeamStatsByPeriod(search.getTeam(), start, end);
                req.setAttribute("stats", stats);
                req.setAttribute("statusMessage",
                        stats.isEmpty() ? "No results." : "Loaded " + stats.size() + " matches.");
            }
        }

        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("addmatch".equals(action)) {
            AddMatchInput input = new AddMatchInput();
            input.setSeasonId(Integer.parseInt(req.getParameter("seasonId")));
            input.setMatchDate(LocalDate.parse(req.getParameter("matchDate")));
            input.setStadium(req.getParameter("stadium"));

            Optional<Integer> homeTeamId = statsService.getTeamIdByName(req.getParameter("homeTeamId"));
            Optional<Integer> awayTeamId = statsService.getTeamIdByName(req.getParameter("awayTeamId"));
            if (homeTeamId.isPresent() && awayTeamId.isPresent()) {
                input.setHomeTeamId(homeTeamId.get());
                input.setAwayTeamId(awayTeamId.get());
                input.setHomeScore(Integer.parseInt(req.getParameter("homeScore")));
                input.setAwayScore(Integer.parseInt(req.getParameter("awayScore")));

                TeamMatchStatsDto homeStats = new TeamMatchStatsDto();
                homeStats.setTeamId(homeTeamId.get());
                homeStats.setPossessionPercent(new BigDecimal(req.getParameter("homePossession")));
                homeStats.setShots(Integer.parseInt(req.getParameter("homeShots")));
                homeStats.setShotsOnTarget(Integer.parseInt(req.getParameter("homeShotsOnTarget")));
                homeStats.setCorners(Integer.parseInt(req.getParameter("homeCorners")));
                homeStats.setFouls(Integer.parseInt(req.getParameter("homeFouls")));
                homeStats.setYellowCards(Integer.parseInt(req.getParameter("homeYellowCards")));
                homeStats.setRedCards(Integer.parseInt(req.getParameter("homeRedCards")));

                TeamMatchStatsDto awayStats = new TeamMatchStatsDto();
                awayStats.setTeamId(awayTeamId.get());
                awayStats.setPossessionPercent(new BigDecimal(req.getParameter("awayPossession")));
                awayStats.setShots(Integer.parseInt(req.getParameter("awayShots")));
                awayStats.setShotsOnTarget(Integer.parseInt(req.getParameter("awayShotsOnTarget")));
                awayStats.setCorners(Integer.parseInt(req.getParameter("awayCorners")));
                awayStats.setFouls(Integer.parseInt(req.getParameter("awayFouls")));
                awayStats.setYellowCards(Integer.parseInt(req.getParameter("awayYellowCards")));
                awayStats.setRedCards(Integer.parseInt(req.getParameter("awayRedCards")));

                input.setHomeStats(homeStats);
                input.setAwayStats(awayStats);
                statsService.addMatchWithStats(input);
            }
            resp.sendRedirect(req.getContextPath() + "/stats");
            return;
        } else if ("editmatch".equals(action)) {
            int matchId = Integer.parseInt(req.getParameter("matchId"));
            MatchEditData data = statsService.getMatchEditData(matchId).orElse(null);
            if (data != null) {
                TeamMatchStatsDto homeStats = new TeamMatchStatsDto();
                homeStats.setTeamId(data.getHomeTeamId());
                homeStats.setPossessionPercent(new BigDecimal(req.getParameter("homePossession")));
                homeStats.setShots(Integer.parseInt(req.getParameter("homeShots")));
                homeStats.setShotsOnTarget(Integer.parseInt(req.getParameter("homeShotsOnTarget")));
                homeStats.setCorners(Integer.parseInt(req.getParameter("homeCorners")));
                homeStats.setFouls(Integer.parseInt(req.getParameter("homeFouls")));
                homeStats.setYellowCards(Integer.parseInt(req.getParameter("homeYellowCards")));
                homeStats.setRedCards(Integer.parseInt(req.getParameter("homeRedCards")));

                TeamMatchStatsDto awayStats = new TeamMatchStatsDto();
                awayStats.setTeamId(data.getAwayTeamId());
                awayStats.setPossessionPercent(new BigDecimal(req.getParameter("awayPossession")));
                awayStats.setShots(Integer.parseInt(req.getParameter("awayShots")));
                awayStats.setShotsOnTarget(Integer.parseInt(req.getParameter("awayShotsOnTarget")));
                awayStats.setCorners(Integer.parseInt(req.getParameter("awayCorners")));
                awayStats.setFouls(Integer.parseInt(req.getParameter("awayFouls")));
                awayStats.setYellowCards(Integer.parseInt(req.getParameter("awayYellowCards")));
                awayStats.setRedCards(Integer.parseInt(req.getParameter("awayRedCards")));

                statsService.updateMatchStats(
                        matchId,
                        Integer.parseInt(req.getParameter("homeScore")),
                        Integer.parseInt(req.getParameter("awayScore")),
                        homeStats,
                        awayStats
                );
            }
            resp.sendRedirect(req.getContextPath() + "/stats");
            return;
        } else if (("deletematch".equals(action))) {
            statsService.deleteMatchWithStats(Integer.parseInt(req.getParameter("matchId")));
        }
        doGet(req, resp);
    }
}

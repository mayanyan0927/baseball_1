package com.example.baseball.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.baseball.domain.DailyPlayerStat;
import com.example.baseball.domain.GameState;
import com.example.baseball.domain.Player;
import com.example.baseball.domain.TeamStanding;
import com.example.baseball.repository.DailyPlayerStatRepository;
import com.example.baseball.repository.GameStateRepository;
import com.example.baseball.repository.PlayerRepository;
import com.example.baseball.repository.TeamStandingRepository;

@Service
public class GameService {

    private final DailyPlayerStatRepository dailyPlayerStatRepository;
    private final GameStateRepository gameStateRepository;
    private final TeamStandingRepository teamStandingRepository;
    private final PlayerRepository playerRepository;

    private final Random random = new Random();

    // 最後に実行した試合の年
    private int lastPlayedYear;

    private final String[] teams = {
            "スワローズ",
            "ジャイアンツ",
            "タイガース",
            "ベイスターズ",
            "カープ",
            "ドラゴンズ"
    };

    private final String[] opponents = {
            "ジャイアンツ",
            "タイガース",
            "ベイスターズ",
            "カープ",
            "ドラゴンズ"
    };

    public GameService(
            DailyPlayerStatRepository dailyPlayerStatRepository,
            GameStateRepository gameStateRepository,
            TeamStandingRepository teamStandingRepository,
            PlayerRepository playerRepository) {

        this.dailyPlayerStatRepository =
                dailyPlayerStatRepository;

        this.gameStateRepository =
                gameStateRepository;

        this.teamStandingRepository =
                teamStandingRepository;

        this.playerRepository =
                playerRepository;
    }

    /**
     * 新しいゲームを開始する
     */
    public GameState startNewGame(Long playerId) {

        GameState state = new GameState();

        state.setPlayerId(playerId);
        state.setCurrentYear(1);
        state.setCurrentGame(1);
        state.setFinished(false);
        state.setOpponent(randomOpponent());

        GameState savedState =
                gameStateRepository.save(state);

        // 新しいゲーム用に順位表を初期化
        teamStandingRepository.deleteAll();

        createStandingsForYear(1);

        lastPlayedYear = 1;

        return savedState;
    }

    /**
     * 1試合を実行する
     */
    public String playGame() {

        GameState state =
                getLatestGameState();

        if (state.getFinished()) {
            return "ゲームはすでに終了しています";
        }

        if (state.getOpponent() == null) {
            state.setOpponent(
                    randomOpponent());
        }

        Long playerId =
                getPlayerId(state);

        int playedYear =
                state.getCurrentYear();

        int playedGame =
                state.getCurrentGame();

        String opponent =
                state.getOpponent();

        lastPlayedYear = playedYear;

        if (teamStandingRepository
                .findByYearNo(playedYear)
                .isEmpty()) {

            createStandingsForYear(
                    playedYear);
        }

        /*
         * 個人成績をランダム生成
         */

        Random yearlyRandom =
                new Random(
                        playerId * 1000
                        + playedYear);

        // 年間の基準打率
        double yearlyBattingRate =
                0.270
                + yearlyRandom.nextGaussian()
                * 0.025;

        yearlyBattingRate =
                Math.max(
                        0.210,
                        Math.min(
                                0.340,
                                yearlyBattingRate));

        // その日の調子で±.030
        double battingRate =
                yearlyBattingRate
                + random.nextGaussian()
                * 0.030;

        battingRate =
                Math.max(
                        0.100,
                        Math.min(
                                0.500,
                                battingRate));
        double homeRunRate = 0.030;
        double doubleRate = 0.180;
        double tripleRate = 0.020;
        double walkRate = 0.080;

        // 1試合3～5打数
        int bats =
                3 + random.nextInt(3);

        /*
         * 1打数ごとに安打判定をする

         */
        int hits = 0;

        for (int i = 0;
                i < bats;
                i++) {

            if (random.nextDouble()
                    < battingRate) {

                hits++;
            }
        }

        int homeRuns = 0;
        int doubles = 0;
        int triples = 0;

        /*
         * 安打1本ずつ種類を判定する
         *
         * どの条件にも当てはまらなければ単打
         */
        for (int i = 0;
                i < hits;
                i++) {

            double hitTypeRandom =
                    random.nextDouble();

            if (hitTypeRandom
                    < homeRunRate) {

                homeRuns++;

            } else if (hitTypeRandom
                    < homeRunRate
                    + tripleRate) {

                triples++;

            } else if (hitTypeRandom
                    < homeRunRate
                    + tripleRate
                    + doubleRate) {

                doubles++;
            }
        }

        /*
         * 四球判定

         */
        int walks = 0;

        for (int i = 0;
                i < bats;
                i++) {

            if (random.nextDouble()
                    < walkRate) {

                walks++;
            }
        }

        // 打点
        int rbi =
                homeRuns
                + random.nextInt(3);

        DailyPlayerStat stat =
                new DailyPlayerStat();

        stat.setPlayerId(playerId);
        stat.setYearNo(playedYear);
        stat.setGameNo(playedGame);
        stat.setDate(LocalDate.now());

        stat.setBats(bats);
        stat.setHit(hits);
        stat.setDoubleHit(doubles);
        stat.setTripleHit(triples);
        stat.setHomeRun(homeRuns);
        stat.setRbi(rbi);
        stat.setFourBall(walks);
        stat.setOpponent(opponent);

        dailyPlayerStatRepository.save(stat);

        /*
         * スワローズの試合結果
         */

        int swallowsScore =
                random.nextInt(11);

        int opponentScore =
                random.nextInt(11);

        String gameResult;

        if (swallowsScore
                > opponentScore) {

            gameResult = "勝利";

        } else if (swallowsScore
                < opponentScore) {

            gameResult = "敗戦";

        } else {

            gameResult = "引き分け";
        }

        updateStanding(
                playedYear,
                "スワローズ",
                opponent,
                swallowsScore,
                opponentScore);

        /*
         * 他球場の2試合
         */

        List<String> otherTeams =
                new ArrayList<>();

        for (String team : teams) {

            if (!team.equals("スワローズ")
                    && !team.equals(opponent)) {

                otherTeams.add(team);
            }
        }

        Collections.shuffle(otherTeams);

        String otherResult1 =
                playOtherGame(
                        playedYear,
                        otherTeams.get(0),
                        otherTeams.get(1));

        String otherResult2 =
                playOtherGame(
                        playedYear,
                        otherTeams.get(2),
                        otherTeams.get(3));

        /*
         * 画面表示用
         */

        String message =
                playedYear + "年目 "
                + playedGame + "試合目<br>"
                + "スワローズ "
                + swallowsScore + " - "
                + opponentScore + " "
                + opponent + "<br>"
                + gameResult + "<br><br>"
                + "個人成績<br>"
                + bats + "打数 "
                + hits + "安打 "
                + doubles + "二塁打 "
                + triples + "三塁打 "
                + homeRuns + "本塁打 "
                + rbi + "打点 "
                + walks + "四球<br><br>"
                + "他球場の結果<br>"
                + otherResult1 + "<br>"
                + otherResult2;

        /*
         * 30試合ごとに対戦相手変更
         */

        if (playedGame == 30
                || playedGame == 60
                || playedGame == 90
                || playedGame == 120) {

            state.setOpponent(
                    randomOpponentExcept(
                            state.getOpponent()));
        }

        /*
         * シーズン進行
         */

        if (playedGame == 150) {

            if (playedYear == 20) {

                state.setFinished(true);

                message +=
                        "<br><br>20年間終了！";

            } else {

                int nextYear =
                        playedYear + 1;

                state.setCurrentYear(
                        nextYear);

                state.setCurrentGame(1);

                state.setOpponent(
                        randomOpponent());

                createStandingsForYear(
                        nextYear);

                message +=
                        "<br><br>"
                        + playedYear
                        + "年目のシーズン終了！<br>"
                        + "次は"
                        + nextYear
                        + "年目です";
            }

        } else {

            state.setCurrentGame(
                    playedGame + 1);
        }

        gameStateRepository.save(state);

        return message;
    }

    /**
     * 最後に試合を実行した年度
     */
    public int getLastPlayedYear() {
        return lastPlayedYear;
    }

    /**
     * 現在年度の順位表
     */
    public List<TeamStanding>
            getCurrentStandings() {

        GameState state =
                getLatestGameState();

        return getStandingsByYear(
                state.getCurrentYear());
    }

    /**
     * 指定年度の順位表
     */
    public List<TeamStanding>
            getStandingsByYear(
                    int yearNo) {

        return teamStandingRepository
                .findByYearNoOrderByWinDescLoseAsc(
                        yearNo);
    }

    /**
     * 現在年度の個人成績
     */
    public PlayerSeasonStats
            getCurrentPlayerStats() {

        GameState state =
                getLatestGameState();

        return getPlayerStatsByYear(
                state.getCurrentYear());
    }

    /**
     * 指定年度の個人成績
     */
    public PlayerSeasonStats
            getPlayerStatsByYear(
                    int yearNo) {

        GameState state =
                getLatestGameState();

        Long playerId =
                getPlayerId(state);

        List<DailyPlayerStat> stats =
                dailyPlayerStatRepository
                        .findByPlayerIdAndYearNo(
                                playerId,
                                yearNo);

        return createPlayerStats(
                yearNo,
                stats);
    }

    /**
     * 通算個人成績
     */
    public PlayerSeasonStats
            getCareerPlayerStats() {

        GameState state =
                getLatestGameState();

        Long playerId =
                getPlayerId(state);

        List<DailyPlayerStat> stats =
                dailyPlayerStatRepository
                        .findByPlayerId(
                                playerId);

        return createPlayerStats(
                0,
                stats);
    }

    /**
     * 個人成績を集計する
     */
    private PlayerSeasonStats
            createPlayerStats(
                    int yearNo,
                    List<DailyPlayerStat> stats) {

        int bats = 0;
        int hits = 0;
        int doubles = 0;
        int triples = 0;
        int homeRuns = 0;
        int rbi = 0;
        int walks = 0;

        for (DailyPlayerStat stat : stats) {

            bats += stat.getBats();
            hits += stat.getHit();
            doubles += stat.getDoubleHit();
            triples += stat.getTripleHit();
            homeRuns += stat.getHomeRun();
            rbi += stat.getRbi();
            walks += stat.getFourBall();
        }

        double battingAverage =
                bats == 0
                        ? 0.0
                        : (double) hits
                                / bats;

        double onBasePercentage =
                bats + walks == 0
                        ? 0.0
                        : (double)
                                (hits + walks)
                                / (bats + walks);

        int singles =
                hits
                - doubles
                - triples
                - homeRuns;

        int totalBases =
                singles
                + doubles * 2
                + triples * 3
                + homeRuns * 4;

        double sluggingPercentage =
                bats == 0
                        ? 0.0
                        : (double)
                                totalBases
                                / bats;

        PlayerSeasonStats result =
                new PlayerSeasonStats();

        result.setYearNo(yearNo);
        result.setGames(stats.size());
        result.setBats(bats);
        result.setHits(hits);
        result.setDoubles(doubles);
        result.setTriples(triples);
        result.setHomeRuns(homeRuns);
        result.setRbi(rbi);
        result.setWalks(walks);

        result.setBattingAverage(
                battingAverage);

        result.setOnBasePercentage(
                onBasePercentage);

        result.setSluggingPercentage(
                sluggingPercentage);

        return result;
    }

    /**
     * 最新のゲーム状態を取得
     */
    private GameState getLatestGameState() {

        return gameStateRepository
                .findTopByOrderByIdDesc()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "ゲーム状態がありません"));
    }

    /**
     * ゲーム状態から選手IDを取得
     */
    private Long getPlayerId(
            GameState state) {

        Long playerId =
                state.getPlayerId();

        if (playerId == null) {

            throw new IllegalStateException(
                    "現在の選手が設定されていません");
        }

        return playerId;
    }

    /**
     * 1年分の順位表を作成
     */
    private void createStandingsForYear(
            int yearNo) {

        for (String teamName : teams) {

            boolean exists =
                    teamStandingRepository
                            .findByYearNoAndTeamName(
                                    yearNo,
                                    teamName)
                            .isPresent();

            if (exists) {
                continue;
            }

            TeamStanding standing =
                    new TeamStanding();

            standing.setYearNo(yearNo);
            standing.setTeamName(teamName);
            standing.setWin(0);
            standing.setLose(0);
            standing.setDraw(0);
            standing.setRun(0);
            standing.setAllowedRun(0);

            teamStandingRepository.save(
                    standing);
        }
    }

    /**
     * 順位データ更新
     */
    private void updateStanding(
            int yearNo,
            String teamAName,
            String teamBName,
            int scoreA,
            int scoreB) {

        TeamStanding teamA =
                teamStandingRepository
                        .findByYearNoAndTeamName(
                                yearNo,
                                teamAName)
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        teamAName
                                        + "の順位データがありません"));

        TeamStanding teamB =
                teamStandingRepository
                        .findByYearNoAndTeamName(
                                yearNo,
                                teamBName)
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        teamBName
                                        + "の順位データがありません"));

        teamA.setRun(
                teamA.getRun()
                + scoreA);

        teamA.setAllowedRun(
                teamA.getAllowedRun()
                + scoreB);

        teamB.setRun(
                teamB.getRun()
                + scoreB);

        teamB.setAllowedRun(
                teamB.getAllowedRun()
                + scoreA);

        if (scoreA > scoreB) {

            teamA.setWin(
                    teamA.getWin() + 1);

            teamB.setLose(
                    teamB.getLose() + 1);

        } else if (scoreA < scoreB) {

            teamA.setLose(
                    teamA.getLose() + 1);

            teamB.setWin(
                    teamB.getWin() + 1);

        } else {

            teamA.setDraw(
                    teamA.getDraw() + 1);

            teamB.setDraw(
                    teamB.getDraw() + 1);
        }

        teamStandingRepository.save(teamA);
        teamStandingRepository.save(teamB);
    }

    /**
     * 他球場の試合
     */
    private String playOtherGame(
            int yearNo,
            String teamA,
            String teamB) {

        int scoreA =
                random.nextInt(11);

        int scoreB =
                random.nextInt(11);

        updateStanding(
                yearNo,
                teamA,
                teamB,
                scoreA,
                scoreB);

        return teamA
                + " "
                + scoreA
                + " - "
                + scoreB
                + " "
                + teamB;
    }

    /**
     * 対戦相手を選ぶ
     */
    private String randomOpponent() {

        return opponents[
                random.nextInt(
                        opponents.length)];
    }

    /**
     * 現在とは違う対戦相手を選ぶ
     */
    private String randomOpponentExcept(
            String currentOpponent) {

        String nextOpponent;

        do {

            nextOpponent =
                    randomOpponent();

        } while (nextOpponent.equals(
                currentOpponent));

        return nextOpponent;
    }

    /**
     * 続きから遊べるゲームがあるか
     */
    public boolean hasSavedGame() {

        return gameStateRepository
                .findTopByOrderByIdDesc()
                .filter(state ->
                        !state.getFinished())
                .isPresent();
    }

    /**
     * 現在プレイ中の選手を取得
     */
    public Player getCurrentPlayer() {

        GameState state =
                getLatestGameState();

        Long playerId =
                getPlayerId(state);

        return playerRepository
                .findById(playerId)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "選手データがありません"));
    }

    /**
     * 現在のゲームを破棄
     */
    @Transactional
    public void discardCurrentGame() {

        GameState state =
                getLatestGameState();

        Long playerId =
                getPlayerId(state);

        // 試合ごとの個人成績を削除
        dailyPlayerStatRepository
                .deleteByPlayerId(
                        playerId);

        // 順位表を削除
        teamStandingRepository
                .deleteAll();

        // ゲーム状態を削除
        gameStateRepository
                .delete(state);

        // 選手を削除
        playerRepository
                .deleteById(playerId);
    }

    /**
     * スワローズの年度別成績を取得
     */
    public List<SwallowsYearResult>
            getSwallowsCareerResults() {

        List<SwallowsYearResult> results =
                new ArrayList<>();

        for (int yearNo = 1;
                yearNo <= 20;
                yearNo++) {

            List<TeamStanding> standings =
                    getStandingsByYear(
                            yearNo);

            for (int i = 0;
                    i < standings.size();
                    i++) {

                TeamStanding standing =
                        standings.get(i);

                if (!standing
                        .getTeamName()
                        .equals("スワローズ")) {

                    continue;
                }

                SwallowsYearResult result =
                        new SwallowsYearResult();

                result.setYearNo(yearNo);

                // Listの0番目が1位なので+1
                result.setRank(i + 1);

                result.setWin(
                        standing.getWin());

                result.setLose(
                        standing.getLose());

                result.setDraw(
                        standing.getDraw());

                result.setRun(
                        standing.getRun());

                result.setAllowedRun(
                        standing.getAllowedRun());

                int decisionGames =
                        standing.getWin()
                        + standing.getLose();

                double winningPercentage =
                        decisionGames == 0
                                ? 0.0
                                : (double)
                                        standing.getWin()
                                        / decisionGames;

                result.setWinningPercentage(
                        winningPercentage);

                results.add(result);

                break;
            }
        }

        return results;
    }

    /**
     * 20年間終了しているか
     */
    public boolean isGameFinished() {

        GameState state =
                getLatestGameState();

        return Boolean.TRUE.equals(
                state.getFinished());
    }
    /**
     * 20年間を完了した過去選手の通算成績を取得
     */
    public List<PastPlayerResult>
            getPastPlayerResults() {

        List<GameState> finishedGames =
                gameStateRepository
                        .findByFinishedTrueOrderByIdDesc();

        List<PastPlayerResult> results =
                new ArrayList<>();

        for (GameState gameState : finishedGames) {

            Long playerId =
                    gameState.getPlayerId();

            if (playerId == null) {
                continue;
            }

            Player player =
                    playerRepository
                            .findById(playerId)
                            .orElse(null);

            if (player == null) {
                continue;
            }

            List<DailyPlayerStat> stats =
                    dailyPlayerStatRepository
                            .findByPlayerId(playerId);

            PlayerSeasonStats careerStats =
                    createPlayerStats(0, stats);

            PastPlayerResult result =
                    new PastPlayerResult();

            result.setPlayerId(playerId);

            result.setPlayerName(
                    player.getPlayerName());

            result.setGames(
                    careerStats.getGames());

            result.setBats(
                    careerStats.getBats());

            result.setHits(
                    careerStats.getHits());

            result.setDoubles(
                    careerStats.getDoubles());

            result.setTriples(
                    careerStats.getTriples());

            result.setHomeRuns(
                    careerStats.getHomeRuns());

            result.setRbi(
                    careerStats.getRbi());

            result.setWalks(
                    careerStats.getWalks());

            result.setBattingAverage(
                    careerStats.getBattingAverage());

            result.setOnBasePercentage(
                    careerStats.getOnBasePercentage());

            result.setSluggingPercentage(
                    careerStats.getSluggingPercentage());

            results.add(result);
        }

        return results;
    }
    /**
     * 1年目から20年目までの年度別個人成績を取得
     */
    public List<PlayerSeasonStats>
            getPlayerYearlyResults() {

        List<PlayerSeasonStats> results =
                new ArrayList<>();

        GameState state =
                getLatestGameState();

        Long playerId =
                getPlayerId(state);

        for (int yearNo = 1;
                yearNo <= 20;
                yearNo++) {

            List<DailyPlayerStat> stats =
                    dailyPlayerStatRepository
                            .findByPlayerIdAndYearNo(
                                    playerId,
                                    yearNo);

            // まだプレイしていない年度は表示しない
            if (stats.isEmpty()) {
                continue;
            }

            PlayerSeasonStats result =
                    createPlayerStats(
                            yearNo,
                            stats);

            results.add(result);
        }

        return results;
    }
}
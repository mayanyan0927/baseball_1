package com.example.baseball.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.baseball.domain.Player;
import com.example.baseball.repository.PlayerRepository;
import com.example.baseball.service.GameService;

@Controller
@RequestMapping("/baseball")
public class GameController {

    private final PlayerRepository playerRepository;
    private final GameService gameService;

    public GameController(
            PlayerRepository playerRepository,
            GameService gameService) {

        this.playerRepository = playerRepository;
        this.gameService = gameService;
    }

    /**
     * 新しいゲームを開始する
     */
    @PostMapping("/game")
    public String game(
            @RequestParam String playerName,
            Model model) {

        Player player = new Player();
        player.setPlayerName(playerName);

        // Playerを保存して、採番されたIDを受け取る
        Player savedPlayer =
                playerRepository.save(player);

        // PlayerのIDを渡してゲーム開始
        gameService.startNewGame(
                savedPlayer.getId());

        model.addAttribute(
                "playerName",
                savedPlayer.getPlayerName());

        model.addAttribute(
                "standings",
                gameService.getCurrentStandings());

        model.addAttribute(
                "playerStats",
                gameService.getCurrentPlayerStats());

        model.addAttribute(
                "careerStats",
                gameService.getCareerPlayerStats());

        return "baseball/game";
    }

    /**
     * 1試合進める
     */
    /**
     * 1試合進める
     */
    @PostMapping("/play")
    public String play(Model model) {

        String result =
                gameService.playGame();

        int playedYear =
                gameService.getLastPlayedYear();

        Player player =
                gameService.getCurrentPlayer();

        model.addAttribute(
                "playerName",
                player.getPlayerName());

        model.addAttribute(
                "result",
                result);

        model.addAttribute(
                "standings",
                gameService.getStandingsByYear(
                        playedYear));

        model.addAttribute(
                "playerStats",
                gameService.getPlayerStatsByYear(
                        playedYear));

        model.addAttribute(
                "careerStats",
                gameService.getCareerPlayerStats());

        boolean gameFinished =
                gameService.isGameFinished();

        model.addAttribute(
                "gameFinished",
                gameFinished);

        // 20年間終了時だけ年度別チーム成績を渡す
        if (gameFinished) {

            model.addAttribute(
                    "swallowsCareerResults",
                    gameService
                            .getSwallowsCareerResults());
            model.addAttribute(
                    "playerYearlyResults",
                    gameService.getPlayerYearlyResults());
        }

        return "baseball/game";
    }
    /**
     * セーブデータを残してタイトルへ戻る
     */
    @PostMapping("/return-title")
    public String returnTitle() {

        // ゲーム状態はすでにDBへ保存されているので、
        // 何も削除せずタイトル画面へ戻る
        return "redirect:/baseball";
    }

    /**
     * 現在のゲームを破棄してタイトルへ戻る
     */
    @PostMapping("/discard")
    public String discardGame() {

        gameService.discardCurrentGame();

        return "redirect:/baseball";
    }

    /**
     * 続きからゲームを再開する
     */
    @GetMapping("/continue")
    public String continueGame(Model model) {

        Player player =
                gameService.getCurrentPlayer();

        model.addAttribute(
                "playerName",
                player.getPlayerName());

        model.addAttribute(
                "standings",
                gameService.getCurrentStandings());

        model.addAttribute(
                "playerStats",
                gameService.getCurrentPlayerStats());

        model.addAttribute(
                "careerStats",
                gameService.getCareerPlayerStats());

        return "baseball/game";
    }
}
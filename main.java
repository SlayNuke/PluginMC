package pl.test.dashboard;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.*;

public class Main extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        
        
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                updateScoreboard(player);
            }
        }, 0L, 20L);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        updateScoreboard(event.getPlayer());
    }

    public void updateScoreboard(Player player) {
        ScoreboardManager manager = Bukkit.getScoreboardManager();
        Scoreboard board = manager.getNewScoreboard();
        Objective obj = board.registerNewObjective("dashboard", "dummy", ChatColor.GOLD + "" + ChatColor.BOLD + "TEST");
        obj.setDisplaySlot(DisplaySlot.SIDEBAR);

        
        String[] lines = {
            " ",
            ChatColor.WHITE + "Rank: " + ChatColor.YELLOW + "%luckperms_prefix%",
            ChatColor.WHITE + "Cash: " + ChatColor.GREEN + "%vault_eco_balance_fixed%$",
            ChatColor.WHITE + "Time: " + ChatColor.AQUA + "%statistic_time_played%",
            "  ",
            ChatColor.GRAY + "www.test.pl"
        };

        int score = lines.length;
        for (String line : lines) {
           
            String formattedLine = PlaceholderAPI.setPlaceholders(player, line);
            Score scoreLine = obj.getScore(ChatColor.translateAlternateColorCodes('&', formattedLine));
            scoreLine.setScore(score);
            score--;
        }

        player.setScoreboard(board);
    }
}
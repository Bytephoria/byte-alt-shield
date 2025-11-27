package team.bytephoria.bytealtshield.platform.paper.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jetbrains.annotations.NotNull;
import team.bytephoria.bytealtshield.platform.paper.PaperPlugin;

public final class PlayerQuitListener implements Listener {

    private final PaperPlugin paperPlugin;
    public PlayerQuitListener(final @NotNull PaperPlugin paperPlugin) {
        this.paperPlugin = paperPlugin;
    }

    @EventHandler
    public void onPlayerQuit(final @NotNull PlayerQuitEvent quitEvent) {
        this.paperPlugin.paperConnectionService().removeUserConnection(quitEvent.getPlayer());
    }

}

package me.lucko.luckperms.placeholders;

import net.luckperms.api.LuckPermsProvider;
import org.allaymc.api.entity.interfaces.EntityPlayer;
import org.allaymc.api.plugin.Plugin;
import org.allaymc.papi.PlaceholderAPI;
import org.allaymc.papi.PlaceholderProcessor;

/**
 * @author daoge_cmd
 */
public class LPPlaceholders extends Plugin implements PlaceholderPlatform {
    @Override
    public void onEnable() {
        PlaceholderAPI.getAPI().registerPlaceholder(this, "luckperms",
                new LPPlaceholderProcessor(new LPPlaceholderProvider(this, LuckPermsProvider.get())));
    }

    protected record LPPlaceholderProcessor(LPPlaceholderProvider provider) implements PlaceholderProcessor {
        @Override
        public String process(EntityPlayer player, String params) {
            return this.provider.onPlaceholderRequest(player, player.getUniqueId(), params);
        }
    }
}

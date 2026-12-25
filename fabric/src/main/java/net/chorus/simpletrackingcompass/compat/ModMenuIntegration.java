package net.chorus.simpletrackingcompass.compat;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.chorus.simpletrackingcompass.screen.TargetSelectorScreen;
import net.chorus.simpletrackingcompass.util.PlayerUtils;
import org.jspecify.annotations.NonNull;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public @NonNull ConfigScreenFactory<TargetSelectorScreen> getModConfigScreenFactory() {
        return parent -> PlayerUtils.isInWorld() ? new TargetSelectorScreen(parent) : null;
    }
}

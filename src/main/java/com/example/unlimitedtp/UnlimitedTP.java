package com.example.unlimitedtp;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

@Mod(modid = "unlimitedtp", name = "Unlimited TP", version = "1.0",
     acceptedMinecraftVersions = "[1.12.2]", acceptableRemoteVersions = "*")
public class UnlimitedTP {
    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandUnlimitedTP()); // overrides vanilla /tp
    }
}

package dmillerw.quadrum;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = "quadrumfix", name = "Quadrum Fix", version = Tags.VERSION, dependencies = "after:Quadrum")
public class QuadrumFix {

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        event.getModLog()
            .info("Quadrum fix mod Loaded succesfully");
    }
}

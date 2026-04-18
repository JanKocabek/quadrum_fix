package sehes.quadrumfix.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import dmillerw.quadrum.Quadrum;

@Mixin(value = Quadrum.class, remap = false)
public class MixinQuadrum {

    /**
     * @author sehes
     *         Fixes GSON version conflict in Regrowth by forcing Lenient mode.
     */
    @Redirect(
        method = "<clinit>",
        at = @At(value = "INVOKE", target = "Lcom/google/gson/GsonBuilder;create()Lcom/google/gson/Gson;"))
    private static Gson makeGsonLenient(GsonBuilder builder) {
        return builder.setLenient()
            .create();
    }
}

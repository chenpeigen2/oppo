package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.LightRevealScrimInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LightRevealScrimViewModel {
    private final LightRevealScrimInteractor interactor;
    private final Flow lightRevealEffect;
    private final Flow maxAlpha;
    private final Flow revealAmount;

    public LightRevealScrimViewModel(LightRevealScrimInteractor lightRevealScrimInteractor) {
        this.interactor = lightRevealScrimInteractor;
        this.lightRevealEffect = lightRevealScrimInteractor.getLightRevealEffect();
        this.revealAmount = lightRevealScrimInteractor.getRevealAmount();
        Flow maxAlpha = lightRevealScrimInteractor.getMaxAlpha();
        LightRevealScrimViewModel$special$$inlined$map$1 lightRevealScrimViewModel$special$$inlined$map$1 = new LightRevealScrimViewModel$special$$inlined$map$1();
        lightRevealScrimViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = maxAlpha;
        VarHandle.storeStoreFence();
        this.maxAlpha = FlowKt.distinctUntilChanged(lightRevealScrimViewModel$special$$inlined$map$1);
    }

    public final Flow getLightRevealEffect() {
        return this.lightRevealEffect;
    }

    public final Flow getMaxAlpha() {
        return this.maxAlpha;
    }

    public final Flow getRevealAmount() {
        return this.revealAmount;
    }

    public final void setWallpaperSupportsAmbientMode(boolean z) {
        this.interactor.setWallpaperSupportsAmbientMode(z);
    }
}

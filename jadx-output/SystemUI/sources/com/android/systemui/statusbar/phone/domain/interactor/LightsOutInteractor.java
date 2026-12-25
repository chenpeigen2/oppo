package com.android.systemui.statusbar.phone.domain.interactor;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LightsOutInteractor {
    private final PerDisplayRepository displaySubcomponentRepo;

    public LightsOutInteractor(PerDisplayRepository perDisplayRepository) {
        this.displaySubcomponentRepo = perDisplayRepository;
    }

    public final Flow isLowProfile(int i) {
        StatusBarModePerDisplayRepository statusBarModeRepo;
        StateFlow statusBarMode;
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.displaySubcomponentRepo.get(i);
        if (systemUIDisplaySubcomponent == null || (statusBarModeRepo = systemUIDisplaySubcomponent.getStatusBarModeRepo()) == null || (statusBarMode = statusBarModeRepo.getStatusBarMode()) == null) {
            return null;
        }
        LightsOutInteractor$isLowProfile$$inlined$map$1 lightsOutInteractor$isLowProfile$$inlined$map$1 = new LightsOutInteractor$isLowProfile$$inlined$map$1();
        lightsOutInteractor$isLowProfile$$inlined$map$1.$this_unsafeTransform$inlined = statusBarMode;
        VarHandle.storeStoreFence();
        return lightsOutInteractor$isLowProfile$$inlined$map$1;
    }
}

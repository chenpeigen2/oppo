package com.oplus.systemui.volume.utils.effect;

import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeMaterialEffectObserver$register$unregisterSuperPower$1 implements Runnable {
    public /* synthetic */ OplusVolumeMaterialEffectObserver$register$superPowerListener$1 $superPowerListener;

    @Override // java.lang.Runnable
    public final void run() {
        SuperPowerSaveSettingsObserver.Companion.getInstance().removeListener(this.$superPowerListener);
    }
}

package com.oplus.systemui.volume.utils.effect;

import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeMaterialEffectObserver$register$superPowerListener$1 implements IObserverListener {
    public /* synthetic */ OplusVolumeMaterialEffectObserver$register$onBaseConditionChanged$1 $onBaseConditionChanged;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        this.$onBaseConditionChanged.run();
    }
}

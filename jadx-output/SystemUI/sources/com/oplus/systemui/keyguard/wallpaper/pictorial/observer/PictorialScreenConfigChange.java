package com.oplus.systemui.keyguard.wallpaper.pictorial.observer;

import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PictorialScreenConfigChange implements ScreenLifecycle.Observer {
    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        KgdLogUtil.i("PictorialScreenConfigChange", "onScreenTurnedOn uploadInstalledEvent");
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        if (pictorialMediator.isTbStyle()) {
            ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getPictorialBuriedHelper().uploadInstalledEvent(pictorialMediator.getContext());
        }
    }
}

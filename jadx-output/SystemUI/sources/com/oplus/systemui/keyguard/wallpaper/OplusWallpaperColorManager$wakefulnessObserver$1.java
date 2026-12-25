package com.oplus.systemui.keyguard.wallpaper;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWallpaperColorManager$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            BuildersKt.launch$default(OplusWallpaperColorManager.INSTANCE.getKgdIoScope(), null, null, new OplusWallpaperColorManager$wakefulnessObserver$1$onFinishedGoingToSleep$1(2, null), 3);
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            BuildersKt.launch$default(OplusWallpaperColorManager.INSTANCE.getKgdIoScope(), null, null, new OplusWallpaperColorManager$wakefulnessObserver$1$onFinishedWakingUp$1(2, null), 3);
        }
    }
}

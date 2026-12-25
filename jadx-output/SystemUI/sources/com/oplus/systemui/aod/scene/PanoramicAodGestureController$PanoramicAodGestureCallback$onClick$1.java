package com.oplus.systemui.aod.scene;

import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.aod.scene.PanoramicAodGestureController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanoramicAodGestureController$PanoramicAodGestureCallback$onClick$1 implements Runnable {
    public /* synthetic */ PanoramicAodGestureController.PanoramicAodGestureCallback this$0;

    @Override // java.lang.Runnable
    public final void run() {
        AodUploadStatistic.writeEventTrackingData(this.this$0.context, "key_panoramic_aod_wake_by_click_count", true);
    }
}

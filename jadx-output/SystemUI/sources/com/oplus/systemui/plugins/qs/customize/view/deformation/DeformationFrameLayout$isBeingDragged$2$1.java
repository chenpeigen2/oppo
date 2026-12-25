package com.oplus.systemui.plugins.qs.customize.view.deformation;

import android.view.MotionEvent;
import android.view.View;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DeformationFrameLayout$isBeingDragged$2$1 implements Runnable {
    public /* synthetic */ View $hostView;

    @Override // java.lang.Runnable
    public final void run() {
        MotionEvent lastSpotLightDownEvent = SharedSpotLightEffect.INSTANCE.getLastSpotLightDownEvent();
        if (lastSpotLightDownEvent != null) {
            SharedSpotLightEffect.onTouchEvent(this.$hostView, lastSpotLightDownEvent);
        }
    }
}

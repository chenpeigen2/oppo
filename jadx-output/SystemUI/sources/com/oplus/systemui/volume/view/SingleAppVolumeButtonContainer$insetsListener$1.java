package com.oplus.systemui.volume.view;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SingleAppVolumeButtonContainer$insetsListener$1 implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public /* synthetic */ SingleAppVolumeButtonContainer this$0;

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        Region region = new Region();
        Rect rect = new Rect();
        Rect rect2 = this.this$0.exclusionRect;
        if (rect2 != null) {
            rect.set(rect2);
            region.set(rect);
        }
        internalInsetsInfo.touchableRegion.set(region);
    }
}

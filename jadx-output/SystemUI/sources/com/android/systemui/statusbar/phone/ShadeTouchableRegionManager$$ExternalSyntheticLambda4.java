package com.android.systemui.statusbar.phone;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShadeTouchableRegionManager$$ExternalSyntheticLambda4 implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public /* synthetic */ ShadeTouchableRegionManager f$0;

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        ShadeTouchableRegionManager shadeTouchableRegionManager = this.f$0;
        if (shadeTouchableRegionManager.shouldMakeEntireScreenTouchable()) {
            internalInsetsInfo.setTouchableInsets(0);
        } else {
            internalInsetsInfo.setTouchableInsets(3);
            internalInsetsInfo.touchableRegion.set(shadeTouchableRegionManager.calculateTouchableRegion());
        }
    }
}

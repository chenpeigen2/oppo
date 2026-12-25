package com.oplus.systemui.volume.utils.material;

import android.view.View;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurRuntime;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumePlatformBlurHostHelper$assignSideAccessoryBackground$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ View $rootView;
    public /* synthetic */ VolumePlatformBlurHostHelper this$0;
    public boolean wasReady;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean zAccess$isSideAccessoryReadyForPlatformBlur = VolumePlatformBlurHostHelper.access$isSideAccessoryReadyForPlatformBlur(this.this$0, view);
        if (zAccess$isSideAccessoryReadyForPlatformBlur && !this.wasReady) {
            VolumeBgBlurRuntime.Companion.getClass();
            if (VolumeBgBlurRuntime.Companion.isInstalledLeaseActive()) {
                this.this$0.bindSideAccessoryPlatformBlur(this.$rootView, view);
            }
        }
        this.wasReady = zAccess$isSideAccessoryReadyForPlatformBlur;
    }
}

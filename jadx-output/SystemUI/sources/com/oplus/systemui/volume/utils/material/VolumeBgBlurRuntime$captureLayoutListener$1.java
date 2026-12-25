package com.oplus.systemui.volume.utils.material;

import android.view.ViewTreeObserver;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurRuntime;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VolumeBgBlurRuntime$captureLayoutListener$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ VolumeBgBlurRuntime this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.this$0.phase == VolumeBgBlurRuntime.Phase.Showing) {
            this.this$0.applyCaptureRegionUpdate();
        }
    }
}

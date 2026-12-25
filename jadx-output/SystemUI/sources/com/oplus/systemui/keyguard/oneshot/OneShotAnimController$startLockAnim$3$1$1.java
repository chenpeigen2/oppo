package com.oplus.systemui.keyguard.oneshot;

import android.os.Trace;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OneShotAnimController$startLockAnim$3$1$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ View $it;
    public /* synthetic */ OneShotAnimController this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.$it.getViewTreeObserver().removeOnPreDrawListener(this);
        SurfaceControl keyguardWindowSurfaceControl = this.this$0.getSurfaceHelper().getKeyguardWindowSurfaceControl();
        if (keyguardWindowSurfaceControl == null || !keyguardWindowSurfaceControl.isValid()) {
            KgdLogUtil.e("OneShotAnimController", "startLockAnim: SC still invalid after draw, abort");
            this.this$0.clearSuppressDepthSceneryIfNeeded("startLockAnim SC abort");
            return true;
        }
        KgdLogUtil.i("OneShotAnimController", "startLockAnim: SC ready after draw");
        Trace.traceBegin(8L, "OneShotAnimController#doStartLockAnim-1");
        this.this$0.doStartLockAnim(keyguardWindowSurfaceControl);
        Trace.traceEnd(8L);
        return true;
    }
}

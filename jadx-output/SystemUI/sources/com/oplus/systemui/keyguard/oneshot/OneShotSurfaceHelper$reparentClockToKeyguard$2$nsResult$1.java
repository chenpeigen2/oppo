package com.oplus.systemui.keyguard.oneshot;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.oneshot.OneShotSurfaceHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1 implements Runnable {
    public /* synthetic */ View $clockViewToRestore;
    public /* synthetic */ ViewGroup $parent;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OneShotSurfaceHelper this$0;

    public /* synthetic */ OneShotSurfaceHelper$reparentClockToKeyguard$2$nsResult$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OneShotSurfaceHelper oneShotSurfaceHelper = this.this$0;
                View view = this.$clockViewToRestore;
                OneShotSurfaceHelper.Companion companion = OneShotSurfaceHelper.Companion;
                oneShotSurfaceHelper.removeClockViewFromScIfNeeded(view, "reparentClockToKeyguard.ns");
                ViewGroup.LayoutParams layoutParams = this.this$0.clockViewLayoutParams;
                if (layoutParams == null) {
                    layoutParams = new ViewGroup.LayoutParams(-1, -1);
                }
                int iCoerceIn = RangesKt___RangesKt.coerceIn(this.this$0.clockViewIndex, 0, this.$parent.getChildCount());
                KgdLogUtil.i("OneShotSurfaceHelper", "reparentClockToKeyguard: add clock begin");
                if (this.$clockViewToRestore.getParent() == null) {
                    this.$parent.addView(this.$clockViewToRestore, iCoerceIn, layoutParams);
                } else {
                    ViewParent parent = this.$clockViewToRestore.getParent();
                    KgdLogUtil.w("OneShotSurfaceHelper", "reparentClockToKeyguard: skip addView, still has parent=" + (parent != null ? parent.getClass().getSimpleName() : null));
                }
                KgdLogUtil.i("OneShotSurfaceHelper", "reparentClockToKeyguard: add clock end");
                ((KeyguardStyleClockControllerImpl) this.this$0.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, "reparentClockToKeyguard");
                KgdLogUtil.i("OneShotSurfaceHelper", "reparentClockToKeyguard: restored at index=" + iCoerceIn);
                this.this$0.setClockTimeViewInSc(false);
                this.this$0.debugBgColorForClock("reparentClockToKeyguard", "#4000FF00");
                break;
            default:
                OneShotSurfaceHelper.access$removeClockViewFromNsIfNeeded(this.this$0, this.$clockViewToRestore, this.$parent, "reparentClockToLauncher.ns");
                break;
        }
    }
}

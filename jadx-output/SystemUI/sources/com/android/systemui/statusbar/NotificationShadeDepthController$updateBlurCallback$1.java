package com.android.systemui.statusbar;

import android.view.Choreographer;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.shade.ShadeStateTraceLogger;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationShadeDepthController$updateBlurCallback$1 implements Choreographer.FrameCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationShadeDepthController this$0;

    public /* synthetic */ NotificationShadeDepthController$updateBlurCallback$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.setUpdateScheduled(false);
                Pair pairComputeBlurAndZoomOut = this.this$0.computeBlurAndZoomOut();
                int iIntValue = ((Number) pairComputeBlurAndZoomOut.component1()).intValue();
                float fFloatValue = ((Number) pairComputeBlurAndZoomOut.component2()).floatValue();
                boolean shouldBlurBeOpaque = this.this$0.getShouldBlurBeOpaque();
                float fZoomOutAsScale = this.this$0.zoomOutAsScale(fFloatValue);
                TrackTracer.Companion.instantForGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "shade_blur_radius", iIntValue);
                this.this$0.getBlurUtils().applyBlur(this.this$0.getRoot().getViewRootImpl(), iIntValue, shouldBlurBeOpaque, fZoomOutAsScale);
                NotificationShadeDepthController.access$onBlurApplied(this.this$0, iIntValue, fFloatValue);
                break;
            default:
                this.this$0.setUpdateScheduled(false);
                this.this$0.onZoomOutChanged(((Number) this.this$0.computeBlurAndZoomOut().component2()).floatValue());
                break;
        }
    }
}

package com.oplus.systemui.notification.headsup.windowframe;

import android.util.Log;
import android.view.MotionEvent;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1 implements CouiMotionForwarder {
    public /* synthetic */ HeadsUpCOUItouchMotionAnimator this$0;

    public final void forwardCancel() {
        HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = this.this$0;
        boolean zAccess$inZoomAnimationRunning = HeadsUpCOUItouchMotionAnimator.access$inZoomAnimationRunning(headsUpCOUItouchMotionAnimator);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("forwardCancel: feeding=", ", inZoomAnimationRunning=", "HeadsUpCOUIMotion-->", headsUpCOUItouchMotionAnimator.couiFeeding, zAccess$inZoomAnimationRunning));
        }
        if (!zAccess$inZoomAnimationRunning) {
            headsUpCOUItouchMotionAnimator.ignoredTouchMotionCallbackEnabledInternal = false;
            headsUpCOUItouchMotionAnimator.forceCancelAndReset("forwardCancel");
        } else {
            headsUpCOUItouchMotionAnimator.getTouchMotionAnimator().cancel();
            headsUpCOUItouchMotionAnimator.couiFeeding = false;
            headsUpCOUItouchMotionAnimator.resetDeltasAndScalesToIdentity();
        }
    }

    @Override // com.oplus.systemui.notification.headsup.windowframe.CouiMotionForwarder
    public final void forwardMotionEvent(MotionEvent motionEvent) {
        HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = this.this$0;
        if (headsUpCOUItouchMotionAnimator.ignoredTouchMotionCallbackEnabledInternal) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3 && actionMasked != 4) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "HeadsUpCOUIMotion-->error: unknown action");
                            return;
                        }
                        return;
                    }
                }
            }
            HeadsUpCOUItouchMotionAnimator.access$couiDispatchEndEvent(headsUpCOUItouchMotionAnimator, motionEvent);
            return;
        }
        HeadsUpCOUItouchMotionAnimator.access$couiDispatchStreamEvent(headsUpCOUItouchMotionAnimator, motionEvent);
    }

    @Override // com.oplus.systemui.notification.headsup.windowframe.CouiMotionForwarder
    public void setDragYCallback(HeadsUpDragYCallback headsUpDragYCallback) {
        this.this$0.dragYCallback = headsUpDragYCallback;
    }
}

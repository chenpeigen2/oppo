package com.android.systemui.deviceentry.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.deviceentry.ui.viewmodel.DeviceEntryUdfpsAccessibilityOverlayViewModel;
import com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UdfpsAccessibilityOverlay extends View {
    public long mLastHoverEnterEventTime;
    public final long tapDurationThreshold;
    public UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay$dispatchGenericMotionEvent$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ UdfpsAccessibilityOverlay this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.setImportantForAccessibility(2);
            this.this$0.setContentDescription(null);
        }
    }

    public UdfpsAccessibilityOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastHoverEnterEventTime = -1L;
        this.tapDurationThreshold = 600L;
        setAccessibilityLiveRegion(2);
        setImportantForAccessibility(2);
        setClickable(false);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (this.udfpsAccessibilityOverlayViewModel == null) {
            return true;
        }
        if (motionEvent.getAction() == 9) {
            this.mLastHoverEnterEventTime = motionEvent.getEventTime();
        }
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            CharSequence udfpsDirectionalFeedbackOnHoverEnterOrMove = getUdfpsAccessibilityOverlayViewModel() instanceof DeviceEntryUdfpsAccessibilityOverlayViewModel ? getUdfpsAccessibilityOverlayViewModel().getUdfpsDirectionalFeedbackOnHoverEnterOrMove(motionEvent, motionEvent.getEventTime() - this.mLastHoverEnterEventTime < 200) : getUdfpsAccessibilityOverlayViewModel().getUdfpsDirectionalFeedbackOnHoverEnterOrMove(motionEvent);
            if (udfpsDirectionalFeedbackOnHoverEnterOrMove != null) {
                setContentDescription(null);
                setImportantForAccessibility(1);
                setContentDescription(udfpsDirectionalFeedbackOnHoverEnterOrMove);
            }
        } else if (motionEvent.getAction() == 10) {
            long j = motionEvent.getEventTime() - this.mLastHoverEnterEventTime < this.tapDurationThreshold ? 600L : 0L;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            postDelayed(anonymousClass2, j);
        }
        return true;
    }

    public final UdfpsAccessibilityOverlayViewModel getUdfpsAccessibilityOverlayViewModel() {
        UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel = this.udfpsAccessibilityOverlayViewModel;
        if (udfpsAccessibilityOverlayViewModel != null) {
            return udfpsAccessibilityOverlayViewModel;
        }
        return null;
    }

    public final void setUdfpsAccessibilityOverlayViewModel(UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel) {
        this.udfpsAccessibilityOverlayViewModel = udfpsAccessibilityOverlayViewModel;
    }
}

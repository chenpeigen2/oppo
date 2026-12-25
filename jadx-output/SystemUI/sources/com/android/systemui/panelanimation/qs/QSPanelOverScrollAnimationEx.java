package com.android.systemui.panelanimation.qs;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QSPanelOverScrollAnimationEx {
    public boolean forbidQsExpansion() {
        return false;
    }

    public boolean handleQSTouch(MotionEvent motionEvent) {
        return false;
    }

    public boolean isOnKeyguardAndExpanded() {
        return false;
    }

    public void resetTouchState() {
    }

    public boolean updateIsBeingDraggedOnTouchDown(MotionEvent motionEvent) {
        return false;
    }

    public void updatePanelExpansion(float f) {
    }

    public void updateQSState(boolean z, boolean z2) {
    }
}

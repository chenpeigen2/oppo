package com.android.systemui.shared.rotation;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RotationButtonController$$ExternalSyntheticLambda2 implements View.OnHoverListener {
    public /* synthetic */ RotationButtonController f$0;

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        RotationButtonController rotationButtonController = this.f$0;
        rotationButtonController.getClass();
        int actionMasked = motionEvent.getActionMasked();
        rotationButtonController.mHoveringRotationSuggestion = actionMasked == 9 || actionMasked == 7;
        rotationButtonController.rescheduleRotationTimeout(true);
        return false;
    }
}

package com.android.systemui.volume.dialog.ringer.ui.util;

import androidx.constraintlayout.motion.widget.MotionLayout;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogRingerDrawerTransitionListener implements MotionLayout.TransitionListener {
    public boolean notifyProgressChangeEnabled = true;
    private final Function1 onProgressChanged;

    public VolumeDialogRingerDrawerTransitionListener(Function1 function1) {
        this.onProgressChanged = function1;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    public void onTransitionChange(MotionLayout motionLayout, int i, int i2, float f) {
        if (this.notifyProgressChangeEnabled) {
            this.onProgressChanged.invoke(Float.valueOf(f));
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    public void onTransitionCompleted(MotionLayout motionLayout, int i) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    public void onTransitionStarted(MotionLayout motionLayout, int i, int i2) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    public void onTransitionTrigger(MotionLayout motionLayout, int i, boolean z, float f) {
    }

    public final void setProgressChangeEnabled(boolean z) {
        this.notifyProgressChangeEnabled = z;
    }
}

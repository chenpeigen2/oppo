package com.coui.appcompat.stepper;

import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.state.COUIStateEffectDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIStepperView$$ExternalSyntheticLambda2 implements View.OnTouchListener {
    public /* synthetic */ COUIStateEffectDrawable f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.f$0;
        int i = COUIStepperView.$r8$clinit;
        if (motionEvent.getActionMasked() == 0) {
            cOUIStateEffectDrawable.setTouched(true);
        }
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return false;
        }
        cOUIStateEffectDrawable.setTouched(false);
        return false;
    }
}

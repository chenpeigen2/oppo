package com.android.systemui.reardisplay;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.haptics.slider.HapticSliderPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RearDisplayInnerDialogDelegate$onCreate$1$3$1 implements View.OnTouchListener {
    public /* synthetic */ HapticSliderPlugin $hapticSliderPlugin;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.$hapticSliderPlugin.onTouchEvent(motionEvent);
        return false;
    }
}

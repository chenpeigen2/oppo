package com.coui.appcompat.poplist;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.state.COUIMaskEffectDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DefaultAdapter$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (view == null) {
            return false;
        }
        Drawable background = view.getBackground();
        if (motionEvent.getActionMasked() == 0 && (background instanceof COUIMaskEffectDrawable)) {
            ((COUIMaskEffectDrawable) background).setTouchEntered();
        }
        if ((motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) || !(background instanceof COUIMaskEffectDrawable)) {
            return false;
        }
        ((COUIMaskEffectDrawable) background).setTouchExited();
        return false;
    }
}

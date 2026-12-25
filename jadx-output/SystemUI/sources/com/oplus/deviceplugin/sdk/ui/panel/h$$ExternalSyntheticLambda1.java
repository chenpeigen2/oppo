package com.oplus.deviceplugin.sdk.ui.panel;

import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class h$$ExternalSyntheticLambda1 implements View.OnTouchListener {
    public /* synthetic */ h f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.f$0.c.g;
        if (cOUISpotLightEffectDrawable == null) {
            return false;
        }
        motionEvent.getClass();
        cOUISpotLightEffectDrawable.onTouchEvent(motionEvent);
        return false;
    }
}

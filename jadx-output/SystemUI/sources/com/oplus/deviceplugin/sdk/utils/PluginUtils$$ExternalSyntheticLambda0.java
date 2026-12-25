package com.oplus.deviceplugin.sdk.utils;

import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PluginUtils$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public /* synthetic */ COUIPressFeedbackHelper f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        COUIPressFeedbackHelper cOUIPressFeedbackHelper = this.f$0;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            cOUIPressFeedbackHelper.executeFeedbackAnimator(true);
            return false;
        }
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
            cOUIPressFeedbackHelper.executeFeedbackAnimator(false);
        }
        return false;
    }
}

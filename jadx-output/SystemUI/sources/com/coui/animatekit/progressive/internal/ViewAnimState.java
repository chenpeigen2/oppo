package com.coui.animatekit.progressive.internal;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewAnimState {
    public float desiredTranslationX;
    private View pendingAlignPeer;
    private Float springValue;
    private Integer targetOffsetX;

    public final float getDesiredTranslationX() {
        return this.desiredTranslationX;
    }

    public final View getPendingAlignPeer() {
        return this.pendingAlignPeer;
    }

    public final Float getSpringValue() {
        return this.springValue;
    }

    public final Integer getTargetOffsetX() {
        return this.targetOffsetX;
    }

    public final void setDesiredTranslationX(float f) {
        this.desiredTranslationX = f;
    }

    public final void setPendingAlignPeer(View view) {
        this.pendingAlignPeer = view;
    }

    public final void setSpringValue(Float f) {
        this.springValue = f;
    }

    public final void setTargetOffsetX(Integer num) {
        this.targetOffsetX = num;
    }
}

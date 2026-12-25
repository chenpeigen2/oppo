package com.oplus.systemui.panelanimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class OplusPanelAnimationExImplKt {
    public static final float responseToStiffness(float f) {
        return (float) Math.pow(6.283185307179586d / (f == 0.0f ? 1.0d : f), 2.0d);
    }
}

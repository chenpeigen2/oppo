package com.android.systemui.animation.back;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BackTransformationKt {
    public static final void applyTo(BackTransformation backTransformation, View view) {
        if (Math.abs(backTransformation.getTranslateX()) <= Float.MAX_VALUE) {
            view.setTranslationX(backTransformation.getTranslateX());
        }
        if (Math.abs(backTransformation.getTranslateY()) <= Float.MAX_VALUE) {
            view.setTranslationY(backTransformation.getTranslateY());
        }
        ScalePivotPosition scalePivotPosition = backTransformation.getScalePivotPosition();
        if (scalePivotPosition != null) {
            scalePivotPosition.applyTo(view);
        }
        if (Math.abs(backTransformation.getScale()) <= Float.MAX_VALUE) {
            view.setScaleX(backTransformation.getScale());
            view.setScaleY(backTransformation.getScale());
        }
    }
}

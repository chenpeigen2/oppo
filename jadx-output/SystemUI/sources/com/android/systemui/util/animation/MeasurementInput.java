package com.android.systemui.util.animation;

import android.view.View;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MeasurementInput {
    public int heightMeasureSpec;
    public int widthMeasureSpec;

    public MeasurementInput(int i, int i2) {
        this.widthMeasureSpec = i;
        this.heightMeasureSpec = i2;
    }

    public final MeasurementInput copy(int i, int i2) {
        return new MeasurementInput(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MeasurementInput)) {
            return false;
        }
        MeasurementInput measurementInput = (MeasurementInput) obj;
        return this.widthMeasureSpec == measurementInput.widthMeasureSpec && this.heightMeasureSpec == measurementInput.heightMeasureSpec;
    }

    public final int getHeight() {
        return View.MeasureSpec.getSize(this.heightMeasureSpec);
    }

    public final int getHeightMeasureSpec() {
        return this.heightMeasureSpec;
    }

    public final int getWidth() {
        return View.MeasureSpec.getSize(this.widthMeasureSpec);
    }

    public final int getWidthMeasureSpec() {
        return this.widthMeasureSpec;
    }

    public final int hashCode() {
        return Integer.hashCode(this.heightMeasureSpec) + (Integer.hashCode(this.widthMeasureSpec) * 31);
    }

    public final void setHeightMeasureSpec(int i) {
        this.heightMeasureSpec = i;
    }

    public final void setWidthMeasureSpec(int i) {
        this.widthMeasureSpec = i;
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("MeasurementInput(widthMeasureSpec=", this.widthMeasureSpec, this.heightMeasureSpec, ", heightMeasureSpec=", ")");
    }
}

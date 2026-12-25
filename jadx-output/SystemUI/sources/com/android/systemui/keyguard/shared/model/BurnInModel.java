package com.android.systemui.keyguard.shared.model;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BurnInModel {
    public static final Companion Companion = new Companion();
    public final float scale;
    public final boolean scaleClockOnly;
    public final int translationX;
    public final int translationY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public /* synthetic */ BurnInModel(int i, int i2, float f, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? 0.9f : f, false);
    }

    public final BurnInModel copy(int i, int i2, float f, boolean z) {
        return new BurnInModel(i, i2, f, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BurnInModel)) {
            return false;
        }
        BurnInModel burnInModel = (BurnInModel) obj;
        return this.translationX == burnInModel.translationX && this.translationY == burnInModel.translationY && Float.compare(this.scale, burnInModel.scale) == 0 && this.scaleClockOnly == burnInModel.scaleClockOnly;
    }

    public final float getScale() {
        return this.scale;
    }

    public final boolean getScaleClockOnly() {
        return this.scaleClockOnly;
    }

    public final int getTranslationX() {
        return this.translationX;
    }

    public final int getTranslationY() {
        return this.translationY;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.scaleClockOnly) + ChangeSize$$ExternalSyntheticOutline0.m(this.scale, MonoSpline$$ExternalSyntheticOutline0.m(this.translationY, Integer.hashCode(this.translationX) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("BurnInModel(translationX=", this.translationX, this.translationY, ", translationY=", ", scale=");
        sbM.append(this.scale);
        sbM.append(", scaleClockOnly=");
        sbM.append(this.scaleClockOnly);
        sbM.append(")");
        return sbM.toString();
    }

    public BurnInModel(int i, int i2, float f, boolean z) {
        this.translationX = i;
        this.translationY = i2;
        this.scale = f;
        this.scaleClockOnly = z;
    }
}

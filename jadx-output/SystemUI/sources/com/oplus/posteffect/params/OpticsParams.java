package com.oplus.posteffect.params;

import android.graphics.Color;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OpticsParams {
    public static final Companion Companion = new Companion();
    public float alpha;
    private Color color;
    public float offsetX;
    public float offsetY;
    public float scaleX;
    public float scaleY;
    public float width;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OpticsParams(Color color, float f, float f2, float f3, float f4, float f5, float f6) {
        this.color = color;
        this.alpha = f;
        this.offsetX = f2;
        this.offsetY = f3;
        this.scaleX = f4;
        this.scaleY = f5;
        this.width = f6;
    }

    public final Color component1() {
        return this.color;
    }

    public final OpticsParams copy(Color color, float f, float f2, float f3, float f4, float f5, float f6) {
        return new OpticsParams(color, f, f2, f3, f4, f5, f6);
    }

    public final void copyFrom(OpticsParams opticsParams) {
        Color colorValueOf;
        if (opticsParams == null || (colorValueOf = opticsParams.color) == null) {
            colorValueOf = Color.valueOf(-1);
        }
        this.color = colorValueOf;
        this.alpha = opticsParams != null ? opticsParams.alpha : 0.0f;
        this.offsetX = opticsParams != null ? opticsParams.offsetX : 0.0f;
        this.offsetY = opticsParams != null ? opticsParams.offsetY : 0.0f;
        this.scaleX = opticsParams != null ? opticsParams.scaleX : 0.0f;
        this.scaleY = opticsParams != null ? opticsParams.scaleY : 0.0f;
        this.width = opticsParams != null ? opticsParams.width : 0.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpticsParams)) {
            return false;
        }
        OpticsParams opticsParams = (OpticsParams) obj;
        return Intrinsics.areEqual(this.color, opticsParams.color) && Float.compare(this.alpha, opticsParams.alpha) == 0 && Float.compare(this.offsetX, opticsParams.offsetX) == 0 && Float.compare(this.offsetY, opticsParams.offsetY) == 0 && Float.compare(this.scaleX, opticsParams.scaleX) == 0 && Float.compare(this.scaleY, opticsParams.scaleY) == 0 && Float.compare(this.width, opticsParams.width) == 0;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final Color getColor() {
        return this.color;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Float.hashCode(this.width) + ChangeSize$$ExternalSyntheticOutline0.m(this.scaleY, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleX, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetY, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetX, ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, this.color.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setColor(Color color) {
        this.color = color;
    }

    public final void setOffsetX(float f) {
        this.offsetX = f;
    }

    public final void setOffsetY(float f) {
        this.offsetY = f;
    }

    public final void setScaleX(float f) {
        this.scaleX = f;
    }

    public final void setScaleY(float f) {
        this.scaleY = f;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OpticsParams(color=");
        sb.append(this.color);
        sb.append(", alpha=");
        sb.append(this.alpha);
        sb.append(", offsetX=");
        sb.append(this.offsetX);
        sb.append(", offsetY=");
        sb.append(this.offsetY);
        sb.append(", scaleX=");
        sb.append(this.scaleX);
        sb.append(", scaleY=");
        sb.append(this.scaleY);
        sb.append(", width=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.width, ')');
    }

    public /* synthetic */ OpticsParams() {
        this(Color.valueOf(-1), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }
}

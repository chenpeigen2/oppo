package com.coui.appcompat.seekbar.listener;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeformedValueBean {
    public float drawProgressScale;
    public float heightBottomDeformedDownValue;
    public float heightBottomDeformedUpValue;
    public float heightTopDeformedDownValue;
    public float heightTopDeformedUpValue;
    public int progress;
    public float scale;
    public float widthDeformedValue;

    public DeformedValueBean(float f, float f2, float f3, float f4, float f5, int i, float f6, float f7) {
        this.heightBottomDeformedUpValue = f;
        this.heightTopDeformedUpValue = f2;
        this.widthDeformedValue = f3;
        this.heightBottomDeformedDownValue = f4;
        this.heightTopDeformedDownValue = f5;
        this.progress = i;
        this.scale = f6;
        this.drawProgressScale = f7;
    }

    public final DeformedValueBean copy(float f, float f2, float f3, float f4, float f5, int i, float f6, float f7) {
        return new DeformedValueBean(f, f2, f3, f4, f5, i, f6, f7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeformedValueBean)) {
            return false;
        }
        DeformedValueBean deformedValueBean = (DeformedValueBean) obj;
        return Float.compare(this.heightBottomDeformedUpValue, deformedValueBean.heightBottomDeformedUpValue) == 0 && Float.compare(this.heightTopDeformedUpValue, deformedValueBean.heightTopDeformedUpValue) == 0 && Float.compare(this.widthDeformedValue, deformedValueBean.widthDeformedValue) == 0 && Float.compare(this.heightBottomDeformedDownValue, deformedValueBean.heightBottomDeformedDownValue) == 0 && Float.compare(this.heightTopDeformedDownValue, deformedValueBean.heightTopDeformedDownValue) == 0 && this.progress == deformedValueBean.progress && Float.compare(this.scale, deformedValueBean.scale) == 0 && Float.compare(this.drawProgressScale, deformedValueBean.drawProgressScale) == 0;
    }

    public final float getDrawProgressScale() {
        return this.drawProgressScale;
    }

    public final float getHeightBottomDeformedDownValue() {
        return this.heightBottomDeformedDownValue;
    }

    public final float getHeightBottomDeformedUpValue() {
        return this.heightBottomDeformedUpValue;
    }

    public final float getHeightTopDeformedDownValue() {
        return this.heightTopDeformedDownValue;
    }

    public final float getHeightTopDeformedUpValue() {
        return this.heightTopDeformedUpValue;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final float getScale() {
        return this.scale;
    }

    public final float getWidthDeformedValue() {
        return this.widthDeformedValue;
    }

    public final int hashCode() {
        return Float.hashCode(this.drawProgressScale) + ChangeSize$$ExternalSyntheticOutline0.m(this.scale, MonoSpline$$ExternalSyntheticOutline0.m(this.progress, ChangeSize$$ExternalSyntheticOutline0.m(this.heightTopDeformedDownValue, ChangeSize$$ExternalSyntheticOutline0.m(this.heightBottomDeformedDownValue, ChangeSize$$ExternalSyntheticOutline0.m(this.widthDeformedValue, ChangeSize$$ExternalSyntheticOutline0.m(this.heightTopDeformedUpValue, Float.hashCode(this.heightBottomDeformedUpValue) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final void setDrawProgressScale(float f) {
        this.drawProgressScale = f;
    }

    public final void setHeightBottomDeformedDownValue(float f) {
        this.heightBottomDeformedDownValue = f;
    }

    public final void setHeightBottomDeformedUpValue(float f) {
        this.heightBottomDeformedUpValue = f;
    }

    public final void setHeightTopDeformedDownValue(float f) {
        this.heightTopDeformedDownValue = f;
    }

    public final void setHeightTopDeformedUpValue(float f) {
        this.heightTopDeformedUpValue = f;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setWidthDeformedValue(float f) {
        this.widthDeformedValue = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeformedValueBean(heightBottomDeformedUpValue=");
        sb.append(this.heightBottomDeformedUpValue);
        sb.append(", heightTopDeformedUpValue=");
        sb.append(this.heightTopDeformedUpValue);
        sb.append(", widthDeformedValue=");
        sb.append(this.widthDeformedValue);
        sb.append(", heightBottomDeformedDownValue=");
        sb.append(this.heightBottomDeformedDownValue);
        sb.append(", heightTopDeformedDownValue=");
        sb.append(this.heightTopDeformedDownValue);
        sb.append(", progress=");
        sb.append(this.progress);
        sb.append(", scale=");
        sb.append(this.scale);
        sb.append(", drawProgressScale=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.drawProgressScale, ')');
    }
}

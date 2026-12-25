package com.coui.appcompat.seekbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeformedValueBean {
    public float mDrawProgressScale;
    public float mHeightBottomDeformedDownValue;
    public float mHeightBottomDeformedUpValue;
    public float mHeightTopDeformedDownValue;
    public float mHeightTopDeformedUpValue;
    public int mProgress;
    public float mScale;
    public float mWidthDeformedValue;

    public DeformedValueBean(int i, float f, float f2, float f3, float f4, float f5) {
        this.mHeightBottomDeformedUpValue = f;
        this.mHeightTopDeformedUpValue = f2;
        this.mWidthDeformedValue = f3;
        this.mHeightBottomDeformedDownValue = f4;
        this.mHeightTopDeformedDownValue = f5;
        this.mProgress = i;
    }

    public float getDrawProgressScale() {
        return this.mDrawProgressScale;
    }

    public float getHeightBottomDeformedDownValue() {
        return this.mHeightBottomDeformedDownValue;
    }

    public float getHeightBottomDeformedUpValue() {
        return this.mHeightBottomDeformedUpValue;
    }

    public float getHeightTopDeformedDownValue() {
        return this.mHeightTopDeformedDownValue;
    }

    public float getHeightTopDeformedUpValue() {
        return this.mHeightTopDeformedUpValue;
    }

    public int getProgress() {
        return this.mProgress;
    }

    public float getScale() {
        return this.mScale;
    }

    public float getWidthDeformedValue() {
        return this.mWidthDeformedValue;
    }

    public void setDrawProgressScale(float f) {
        this.mDrawProgressScale = f;
    }

    public void setHeightBottomDeformedDownValue(float f) {
        this.mHeightBottomDeformedDownValue = f;
    }

    public void setHeightBottomDeformedUpValue(float f) {
        this.mHeightBottomDeformedUpValue = f;
    }

    public void setHeightTopDeformedDownValue(float f) {
        this.mHeightTopDeformedDownValue = f;
    }

    public void setHeightTopDeformedUpValue(float f) {
        this.mHeightTopDeformedUpValue = f;
    }

    public void setProgress(int i) {
        this.mProgress = i;
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setWidthDeformedValue(float f) {
        this.mWidthDeformedValue = f;
    }
}

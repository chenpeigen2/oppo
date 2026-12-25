package com.coui.appcompat.seekbar.effect;

import com.coui.appcompat.seekbar.listener.DeformedValueBean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeformationEffectParams extends EffectParams {
    public static final Companion Companion = new Companion();
    public float curBottomDeformationValue;
    public float curTopDeformationValue;
    public float flingDampingRatio;
    public float flingFrequency;
    public float flingLinearDamping;
    public float heightBottomDeformedDownValue;
    public float heightBottomDeformedUpValue;
    public float heightTopDeformedDownValue;
    public float heightTopDeformedUpValue;
    public float maxHeightDeformedValue;
    public int maxMovingDistance;
    public float maxWidthDeformedValue;
    public float widthDeformedValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final float getCurBottomDeformationValue() {
        return this.curBottomDeformationValue;
    }

    public final float getCurTopDeformationValue() {
        return this.curTopDeformationValue;
    }

    public final float getFlingDampingRatio() {
        return this.flingDampingRatio;
    }

    public final float getFlingFrequency() {
        return this.flingFrequency;
    }

    public final float getFlingLinearDamping() {
        return this.flingLinearDamping;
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

    public final float getMaxHeightDeformedValue() {
        return this.maxHeightDeformedValue;
    }

    public final int getMaxMovingDistance() {
        return this.maxMovingDistance;
    }

    public final float getMaxWidthDeformedValue() {
        return this.maxWidthDeformedValue;
    }

    public final float getWidthDeformedValue() {
        return this.widthDeformedValue;
    }

    public final void setCurBottomDeformationValue(float f) {
        this.curBottomDeformationValue = f;
    }

    public final void setCurTopDeformationValue(float f) {
        this.curTopDeformationValue = f;
    }

    public final void setFlingDampingRatio(float f) {
        this.flingDampingRatio = f;
    }

    public final void setFlingFrequency(float f) {
        this.flingFrequency = f;
    }

    public final void setFlingLinearDamping(float f) {
        this.flingLinearDamping = f;
    }

    public final void setFromBean(DeformedValueBean deformedValueBean) {
        if (deformedValueBean != null) {
            this.heightBottomDeformedUpValue = deformedValueBean.getHeightBottomDeformedUpValue();
            this.heightTopDeformedUpValue = deformedValueBean.getHeightTopDeformedUpValue();
            this.widthDeformedValue = deformedValueBean.getWidthDeformedValue();
            this.heightBottomDeformedDownValue = deformedValueBean.getHeightBottomDeformedDownValue();
            this.heightTopDeformedDownValue = deformedValueBean.getHeightTopDeformedDownValue();
        }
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

    public final void setMaxHeightDeformedValue(float f) {
        this.maxHeightDeformedValue = f;
    }

    public final void setMaxMovingDistance(int i) {
        this.maxMovingDistance = i;
    }

    public final void setMaxWidthDeformedValue(float f) {
        this.maxWidthDeformedValue = f;
    }

    public final void setWidthDeformedValue(float f) {
        this.widthDeformedValue = f;
    }

    public final DeformedValueBean toBean(int i, float f, float f2) {
        return new DeformedValueBean(this.heightBottomDeformedUpValue, this.heightTopDeformedUpValue, this.widthDeformedValue, this.heightBottomDeformedDownValue, this.heightTopDeformedDownValue, i, f, f2);
    }
}

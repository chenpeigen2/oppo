package com.coui.appcompat.searchview.params;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class IconCollapseToNormalParamsHigh implements IconCollapseToNormalParams {
    public float mBounce;
    public float mFadeSpringMinimumVisibleChange;
    public float mFunctionalButtonEndScale;
    public float mIconExpandSpringMinimumVisibleChange;
    public float mResponse;
    public float mToolbarIconMinimumVisibleChange;
    public float mToolbarIconSpringBounce;
    public float mToolbarIconSpringResponse;
    public float mToolbarInitScale;

    public IconCollapseToNormalParamsHigh(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.mToolbarInitScale = f;
        this.mFunctionalButtonEndScale = f2;
        this.mBounce = f3;
        this.mResponse = f4;
        this.mToolbarIconSpringBounce = f5;
        this.mToolbarIconSpringResponse = f6;
        this.mToolbarIconMinimumVisibleChange = f7;
        this.mIconExpandSpringMinimumVisibleChange = f8;
        this.mFadeSpringMinimumVisibleChange = f9;
    }

    public final IconCollapseToNormalParamsHigh copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        return new IconCollapseToNormalParamsHigh(f, f2, f3, f4, f5, f6, f7, f8, f9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconCollapseToNormalParamsHigh)) {
            return false;
        }
        IconCollapseToNormalParamsHigh iconCollapseToNormalParamsHigh = (IconCollapseToNormalParamsHigh) obj;
        return Float.compare(this.mToolbarInitScale, iconCollapseToNormalParamsHigh.mToolbarInitScale) == 0 && Float.compare(this.mFunctionalButtonEndScale, iconCollapseToNormalParamsHigh.mFunctionalButtonEndScale) == 0 && Float.compare(this.mBounce, iconCollapseToNormalParamsHigh.mBounce) == 0 && Float.compare(this.mResponse, iconCollapseToNormalParamsHigh.mResponse) == 0 && Float.compare(this.mToolbarIconSpringBounce, iconCollapseToNormalParamsHigh.mToolbarIconSpringBounce) == 0 && Float.compare(this.mToolbarIconSpringResponse, iconCollapseToNormalParamsHigh.mToolbarIconSpringResponse) == 0 && Float.compare(this.mToolbarIconMinimumVisibleChange, iconCollapseToNormalParamsHigh.mToolbarIconMinimumVisibleChange) == 0 && Float.compare(this.mIconExpandSpringMinimumVisibleChange, iconCollapseToNormalParamsHigh.mIconExpandSpringMinimumVisibleChange) == 0 && Float.compare(this.mFadeSpringMinimumVisibleChange, iconCollapseToNormalParamsHigh.mFadeSpringMinimumVisibleChange) == 0;
    }

    @Override // com.coui.appcompat.searchview.params.IconCollapseToNormalParams
    public float getBounce() {
        return this.mBounce;
    }

    @Override // com.coui.appcompat.searchview.params.IconCollapseToNormalParams
    public float getFadeSpringMinimumVisibleChange() {
        return this.mFadeSpringMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.searchview.params.IconCollapseToNormalParams
    public float getFunctionalButtonEndScale() {
        return this.mFunctionalButtonEndScale;
    }

    @Override // com.coui.appcompat.searchview.params.IconCollapseToNormalParams
    public float getIconExpandSpringMinimumVisibleChange() {
        return this.mIconExpandSpringMinimumVisibleChange;
    }

    public final float getMBounce() {
        return this.mBounce;
    }

    public final float getMFadeSpringMinimumVisibleChange() {
        return this.mFadeSpringMinimumVisibleChange;
    }

    public final float getMFunctionalButtonEndScale() {
        return this.mFunctionalButtonEndScale;
    }

    public final float getMIconExpandSpringMinimumVisibleChange() {
        return this.mIconExpandSpringMinimumVisibleChange;
    }

    public final float getMResponse() {
        return this.mResponse;
    }

    public final float getMToolbarIconMinimumVisibleChange() {
        return this.mToolbarIconMinimumVisibleChange;
    }

    public final float getMToolbarIconSpringBounce() {
        return this.mToolbarIconSpringBounce;
    }

    public final float getMToolbarIconSpringResponse() {
        return this.mToolbarIconSpringResponse;
    }

    public final float getMToolbarInitScale() {
        return this.mToolbarInitScale;
    }

    @Override // com.coui.appcompat.searchview.params.IconCollapseToNormalParams
    public float getResponse() {
        return this.mResponse;
    }

    @Override // com.coui.appcompat.searchview.params.IconCollapseToNormalParams
    public float getToolbarIconMinimumVisibleChange() {
        return this.mToolbarIconMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.searchview.params.IconCollapseToNormalParams
    public float getToolbarIconSpringBounce() {
        return this.mToolbarIconSpringBounce;
    }

    @Override // com.coui.appcompat.searchview.params.IconCollapseToNormalParams
    public float getToolbarIconSpringResponse() {
        return this.mToolbarIconSpringResponse;
    }

    @Override // com.coui.appcompat.searchview.params.IconCollapseToNormalParams
    public float getToolbarInitScale() {
        return this.mToolbarInitScale;
    }

    public final int hashCode() {
        return Float.hashCode(this.mFadeSpringMinimumVisibleChange) + ChangeSize$$ExternalSyntheticOutline0.m(this.mIconExpandSpringMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.mToolbarIconMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.mToolbarIconSpringResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.mToolbarIconSpringBounce, ChangeSize$$ExternalSyntheticOutline0.m(this.mResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.mBounce, ChangeSize$$ExternalSyntheticOutline0.m(this.mFunctionalButtonEndScale, Float.hashCode(this.mToolbarInitScale) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setMBounce(float f) {
        this.mBounce = f;
    }

    public final void setMFadeSpringMinimumVisibleChange(float f) {
        this.mFadeSpringMinimumVisibleChange = f;
    }

    public final void setMFunctionalButtonEndScale(float f) {
        this.mFunctionalButtonEndScale = f;
    }

    public final void setMIconExpandSpringMinimumVisibleChange(float f) {
        this.mIconExpandSpringMinimumVisibleChange = f;
    }

    public final void setMResponse(float f) {
        this.mResponse = f;
    }

    public final void setMToolbarIconMinimumVisibleChange(float f) {
        this.mToolbarIconMinimumVisibleChange = f;
    }

    public final void setMToolbarIconSpringBounce(float f) {
        this.mToolbarIconSpringBounce = f;
    }

    public final void setMToolbarIconSpringResponse(float f) {
        this.mToolbarIconSpringResponse = f;
    }

    public final void setMToolbarInitScale(float f) {
        this.mToolbarInitScale = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IconCollapseToNormalParamsHigh(mToolbarInitScale=");
        sb.append(this.mToolbarInitScale);
        sb.append(", mFunctionalButtonEndScale=");
        sb.append(this.mFunctionalButtonEndScale);
        sb.append(", mBounce=");
        sb.append(this.mBounce);
        sb.append(", mResponse=");
        sb.append(this.mResponse);
        sb.append(", mToolbarIconSpringBounce=");
        sb.append(this.mToolbarIconSpringBounce);
        sb.append(", mToolbarIconSpringResponse=");
        sb.append(this.mToolbarIconSpringResponse);
        sb.append(", mToolbarIconMinimumVisibleChange=");
        sb.append(this.mToolbarIconMinimumVisibleChange);
        sb.append(", mIconExpandSpringMinimumVisibleChange=");
        sb.append(this.mIconExpandSpringMinimumVisibleChange);
        sb.append(", mFadeSpringMinimumVisibleChange=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.mFadeSpringMinimumVisibleChange, ')');
    }
}

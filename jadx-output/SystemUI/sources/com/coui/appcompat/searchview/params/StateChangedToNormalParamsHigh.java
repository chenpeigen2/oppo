package com.coui.appcompat.searchview.params;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StateChangedToNormalParamsHigh implements StateChangedToNormalParams {
    public float mBounce;
    public float mFunBtnMinimumVisibleChange;
    public float mFunctionalButtonEndScale;
    public float mOuterBtnMinimumVisibleChange;
    public float mOuterButtonInitScale;
    public float mResponse;
    public float mStateSpringMinimumVisibleChange;

    public StateChangedToNormalParamsHigh(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.mFunctionalButtonEndScale = f;
        this.mOuterButtonInitScale = f2;
        this.mBounce = f3;
        this.mResponse = f4;
        this.mStateSpringMinimumVisibleChange = f5;
        this.mFunBtnMinimumVisibleChange = f6;
        this.mOuterBtnMinimumVisibleChange = f7;
    }

    public final StateChangedToNormalParamsHigh copy(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        return new StateChangedToNormalParamsHigh(f, f2, f3, f4, f5, f6, f7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StateChangedToNormalParamsHigh)) {
            return false;
        }
        StateChangedToNormalParamsHigh stateChangedToNormalParamsHigh = (StateChangedToNormalParamsHigh) obj;
        return Float.compare(this.mFunctionalButtonEndScale, stateChangedToNormalParamsHigh.mFunctionalButtonEndScale) == 0 && Float.compare(this.mOuterButtonInitScale, stateChangedToNormalParamsHigh.mOuterButtonInitScale) == 0 && Float.compare(this.mBounce, stateChangedToNormalParamsHigh.mBounce) == 0 && Float.compare(this.mResponse, stateChangedToNormalParamsHigh.mResponse) == 0 && Float.compare(this.mStateSpringMinimumVisibleChange, stateChangedToNormalParamsHigh.mStateSpringMinimumVisibleChange) == 0 && Float.compare(this.mFunBtnMinimumVisibleChange, stateChangedToNormalParamsHigh.mFunBtnMinimumVisibleChange) == 0 && Float.compare(this.mOuterBtnMinimumVisibleChange, stateChangedToNormalParamsHigh.mOuterBtnMinimumVisibleChange) == 0;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getBounce() {
        return this.mBounce;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getFunBtnBounce() {
        return 0.25f;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getFunBtnMinimumVisibleChange() {
        return this.mFunBtnMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getFunBtnResponse() {
        return 0.5f;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getFunctionalButtonEndScale() {
        return this.mFunctionalButtonEndScale;
    }

    public final float getMBounce() {
        return this.mBounce;
    }

    public final float getMFunBtnMinimumVisibleChange() {
        return this.mFunBtnMinimumVisibleChange;
    }

    public final float getMFunctionalButtonEndScale() {
        return this.mFunctionalButtonEndScale;
    }

    public final float getMOuterBtnMinimumVisibleChange() {
        return this.mOuterBtnMinimumVisibleChange;
    }

    public final float getMOuterButtonInitScale() {
        return this.mOuterButtonInitScale;
    }

    public final float getMResponse() {
        return this.mResponse;
    }

    public final float getMStateSpringMinimumVisibleChange() {
        return this.mStateSpringMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getOuterBtnBounce() {
        return 0.3f;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getOuterBtnMinimumVisibleChange() {
        return this.mOuterBtnMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getOuterBtnResponse() {
        return 0.4f;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getOuterButtonInitScale() {
        return this.mOuterButtonInitScale;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getResponse() {
        return this.mResponse;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToNormalParams
    public float getStateSpringMinimumVisibleChange() {
        return this.mStateSpringMinimumVisibleChange;
    }

    public final int hashCode() {
        return Float.hashCode(this.mOuterBtnMinimumVisibleChange) + ChangeSize$$ExternalSyntheticOutline0.m(this.mFunBtnMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.mStateSpringMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.mResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.mBounce, ChangeSize$$ExternalSyntheticOutline0.m(this.mOuterButtonInitScale, Float.hashCode(this.mFunctionalButtonEndScale) * 31, 31), 31), 31), 31), 31);
    }

    public final void setMBounce(float f) {
        this.mBounce = f;
    }

    public final void setMFunBtnMinimumVisibleChange(float f) {
        this.mFunBtnMinimumVisibleChange = f;
    }

    public final void setMFunctionalButtonEndScale(float f) {
        this.mFunctionalButtonEndScale = f;
    }

    public final void setMOuterBtnMinimumVisibleChange(float f) {
        this.mOuterBtnMinimumVisibleChange = f;
    }

    public final void setMOuterButtonInitScale(float f) {
        this.mOuterButtonInitScale = f;
    }

    public final void setMResponse(float f) {
        this.mResponse = f;
    }

    public final void setMStateSpringMinimumVisibleChange(float f) {
        this.mStateSpringMinimumVisibleChange = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StateChangedToNormalParamsHigh(mFunctionalButtonEndScale=");
        sb.append(this.mFunctionalButtonEndScale);
        sb.append(", mOuterButtonInitScale=");
        sb.append(this.mOuterButtonInitScale);
        sb.append(", mBounce=");
        sb.append(this.mBounce);
        sb.append(", mResponse=");
        sb.append(this.mResponse);
        sb.append(", mStateSpringMinimumVisibleChange=");
        sb.append(this.mStateSpringMinimumVisibleChange);
        sb.append(", mFunBtnMinimumVisibleChange=");
        sb.append(this.mFunBtnMinimumVisibleChange);
        sb.append(", mOuterBtnMinimumVisibleChange=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.mOuterBtnMinimumVisibleChange, ')');
    }
}

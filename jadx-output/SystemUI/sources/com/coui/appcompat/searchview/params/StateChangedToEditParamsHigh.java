package com.coui.appcompat.searchview.params;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StateChangedToEditParamsHigh implements StateChangedToEditParams {
    public float mBounce;
    public float mFunBtnMinimumVisibleChange;
    public float mFunctionalButtonInitScale;
    public float mOuterBtnMinimumVisibleChange;
    public float mOuterButtonEndScale;
    public float mResponse;
    public float mStateSpringMinimumVisibleChange;

    public StateChangedToEditParamsHigh(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.mFunctionalButtonInitScale = f;
        this.mOuterButtonEndScale = f2;
        this.mBounce = f3;
        this.mResponse = f4;
        this.mStateSpringMinimumVisibleChange = f5;
        this.mFunBtnMinimumVisibleChange = f6;
        this.mOuterBtnMinimumVisibleChange = f7;
    }

    public final StateChangedToEditParamsHigh copy(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        return new StateChangedToEditParamsHigh(f, f2, f3, f4, f5, f6, f7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StateChangedToEditParamsHigh)) {
            return false;
        }
        StateChangedToEditParamsHigh stateChangedToEditParamsHigh = (StateChangedToEditParamsHigh) obj;
        return Float.compare(this.mFunctionalButtonInitScale, stateChangedToEditParamsHigh.mFunctionalButtonInitScale) == 0 && Float.compare(this.mOuterButtonEndScale, stateChangedToEditParamsHigh.mOuterButtonEndScale) == 0 && Float.compare(this.mBounce, stateChangedToEditParamsHigh.mBounce) == 0 && Float.compare(this.mResponse, stateChangedToEditParamsHigh.mResponse) == 0 && Float.compare(this.mStateSpringMinimumVisibleChange, stateChangedToEditParamsHigh.mStateSpringMinimumVisibleChange) == 0 && Float.compare(this.mFunBtnMinimumVisibleChange, stateChangedToEditParamsHigh.mFunBtnMinimumVisibleChange) == 0 && Float.compare(this.mOuterBtnMinimumVisibleChange, stateChangedToEditParamsHigh.mOuterBtnMinimumVisibleChange) == 0;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getBounce() {
        return this.mBounce;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getFunBtnBounce() {
        return 0.25f;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getFunBtnMinimumVisibleChange() {
        return this.mFunBtnMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getFunBtnResponse() {
        return 0.5f;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getFunctionalButtonInitScale() {
        return this.mFunctionalButtonInitScale;
    }

    public final float getMBounce() {
        return this.mBounce;
    }

    public final float getMFunBtnMinimumVisibleChange() {
        return this.mFunBtnMinimumVisibleChange;
    }

    public final float getMFunctionalButtonInitScale() {
        return this.mFunctionalButtonInitScale;
    }

    public final float getMOuterBtnMinimumVisibleChange() {
        return this.mOuterBtnMinimumVisibleChange;
    }

    public final float getMOuterButtonEndScale() {
        return this.mOuterButtonEndScale;
    }

    public final float getMResponse() {
        return this.mResponse;
    }

    public final float getMStateSpringMinimumVisibleChange() {
        return this.mStateSpringMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getOuterBtnBounce() {
        return 0.25f;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getOuterBtnMinimumVisibleChange() {
        return this.mOuterBtnMinimumVisibleChange;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getOuterBtnResponse() {
        return 0.5f;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getOuterButtonEndScale() {
        return this.mOuterButtonEndScale;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getResponse() {
        return this.mResponse;
    }

    @Override // com.coui.appcompat.searchview.params.StateChangedToEditParams
    public float getStateSpringMinimumVisibleChange() {
        return this.mStateSpringMinimumVisibleChange;
    }

    public final int hashCode() {
        return Float.hashCode(this.mOuterBtnMinimumVisibleChange) + ChangeSize$$ExternalSyntheticOutline0.m(this.mFunBtnMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.mStateSpringMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.mResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.mBounce, ChangeSize$$ExternalSyntheticOutline0.m(this.mOuterButtonEndScale, Float.hashCode(this.mFunctionalButtonInitScale) * 31, 31), 31), 31), 31), 31);
    }

    public final void setMBounce(float f) {
        this.mBounce = f;
    }

    public final void setMFunBtnMinimumVisibleChange(float f) {
        this.mFunBtnMinimumVisibleChange = f;
    }

    public final void setMFunctionalButtonInitScale(float f) {
        this.mFunctionalButtonInitScale = f;
    }

    public final void setMOuterBtnMinimumVisibleChange(float f) {
        this.mOuterBtnMinimumVisibleChange = f;
    }

    public final void setMOuterButtonEndScale(float f) {
        this.mOuterButtonEndScale = f;
    }

    public final void setMResponse(float f) {
        this.mResponse = f;
    }

    public final void setMStateSpringMinimumVisibleChange(float f) {
        this.mStateSpringMinimumVisibleChange = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StateChangedToEditParamsHigh(mFunctionalButtonInitScale=");
        sb.append(this.mFunctionalButtonInitScale);
        sb.append(", mOuterButtonEndScale=");
        sb.append(this.mOuterButtonEndScale);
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

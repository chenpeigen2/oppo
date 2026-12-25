package com.android.systemui.biometrics.ui;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptIconState {
    private final BiometricAuthIconViewModel.BiometricAuthModalities activeBiometricAuthType;
    public final int asset;
    public final int contentDescriptionId;
    public final float rotation;
    public final boolean shouldAnimate;
    public final boolean shouldLoop;
    public final boolean showingError;

    public PromptIconState(int i, boolean z, boolean z2, int i2, float f, BiometricAuthIconViewModel.BiometricAuthModalities biometricAuthModalities, boolean z3) {
        this.asset = i;
        this.shouldAnimate = z;
        this.shouldLoop = z2;
        this.contentDescriptionId = i2;
        this.rotation = f;
        this.activeBiometricAuthType = biometricAuthModalities;
        this.showingError = z3;
    }

    public final BiometricAuthIconViewModel.BiometricAuthModalities component6() {
        return this.activeBiometricAuthType;
    }

    public final PromptIconState copy(int i, boolean z, boolean z2, int i2, float f, BiometricAuthIconViewModel.BiometricAuthModalities biometricAuthModalities, boolean z3) {
        return new PromptIconState(i, z, z2, i2, f, biometricAuthModalities, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromptIconState)) {
            return false;
        }
        PromptIconState promptIconState = (PromptIconState) obj;
        return this.asset == promptIconState.asset && this.shouldAnimate == promptIconState.shouldAnimate && this.shouldLoop == promptIconState.shouldLoop && this.contentDescriptionId == promptIconState.contentDescriptionId && Float.compare(this.rotation, promptIconState.rotation) == 0 && this.activeBiometricAuthType == promptIconState.activeBiometricAuthType && this.showingError == promptIconState.showingError;
    }

    public final BiometricAuthIconViewModel.BiometricAuthModalities getActiveBiometricAuthType() {
        return this.activeBiometricAuthType;
    }

    public final int getAsset() {
        return this.asset;
    }

    public final int getContentDescriptionId() {
        return this.contentDescriptionId;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final boolean getShouldAnimate() {
        return this.shouldAnimate;
    }

    public final boolean getShouldLoop() {
        return this.shouldLoop;
    }

    public final boolean getShowingError() {
        return this.showingError;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.showingError) + ((this.activeBiometricAuthType.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.rotation, MonoSpline$$ExternalSyntheticOutline0.m(this.contentDescriptionId, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.asset) * 31, 31, this.shouldAnimate), 31, this.shouldLoop), 31), 31)) * 31);
    }

    public String toString() {
        BiometricAuthIconViewModel.BiometricAuthModalities biometricAuthModalities = this.activeBiometricAuthType;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("PromptIconState(asset=", this.asset, ", shouldAnimate=", ", shouldLoop=", this.shouldAnimate);
        PromptIconState$$ExternalSyntheticOutline0.m(this.contentDescriptionId, ", contentDescriptionId=", ", rotation=", sbM, this.shouldLoop);
        sbM.append(this.rotation);
        sbM.append(", activeBiometricAuthType=");
        sbM.append(biometricAuthModalities);
        sbM.append(", showingError=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.showingError);
    }
}

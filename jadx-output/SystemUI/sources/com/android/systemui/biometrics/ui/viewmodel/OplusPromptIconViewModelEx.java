package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.display.shared.model.DisplayRotation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusPromptIconViewModelEx {
    public int getCoexIconViewAsset(PromptAuthState promptAuthState, boolean z, boolean z2, boolean z3, boolean z4) {
        if (promptAuthState.isAuthenticatedAndExplicitlyConfirmed()) {
            return R.raw.fingerprint_dialogue_unlocked_to_checkmark_success_lottie;
        }
        if (z2) {
            return z4 ? R.raw.fingerprint_dialogue_error_to_unlock_lottie : R.raw.fingerprint_dialogue_fingerprint_to_unlock_lottie;
        }
        if (promptAuthState.isAuthenticated) {
            return z4 ? R.raw.fingerprint_dialogue_error_to_success_lottie : R.raw.fingerprint_dialogue_fingerprint_to_success_lottie;
        }
        if (z) {
            return z4 ? R.raw.fingerprint_dialogue_error_to_fingerprint_lottie : R.raw.fingerprint_dialogue_fingerprint_to_error_lottie;
        }
        if (z3) {
            return R.raw.fingerprint_dialogue_fingerprint_to_error_lottie;
        }
        return -1;
    }

    public int getFaceIconViewAsset(PromptAuthState promptAuthState, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = promptAuthState.isAuthenticated;
        return (z5 && z2) ? R.raw.face_dialog_wink_from_dark : z5 ? R.raw.face_dialog_dark_to_checkmark : R.raw.face_dialog_idle_static;
    }

    public int getFingerprintIconViewAsset(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z) {
            return z4 ? R.raw.fingerprint_dialogue_error_to_success_lottie : R.raw.fingerprint_dialogue_fingerprint_to_success_lottie;
        }
        if (z2) {
            return z4 ? R.raw.fingerprint_dialogue_error_to_fingerprint_lottie : R.raw.fingerprint_dialogue_fingerprint_to_error_lottie;
        }
        if (z3) {
            return R.raw.fingerprint_dialogue_fingerprint_to_error_lottie;
        }
        return -1;
    }

    public int getSfpsIconViewAsset(DisplayRotation displayRotation, boolean z, boolean z2, PromptAuthState promptAuthState, boolean z3, boolean z4) {
        int iOrdinal = displayRotation.ordinal();
        return iOrdinal != 1 ? iOrdinal != 3 ? z2 ? R.raw.biometricprompt_rear_landscape_base : z ? R.raw.biometricprompt_folded_base_default : R.raw.biometricprompt_landscape_base : z2 ? R.raw.biometricprompt_rear_portrait_base : z ? R.raw.biometricprompt_folded_base_bottomright : R.raw.biometricprompt_portrait_base_bottomright : z2 ? R.raw.biometricprompt_rear_portrait_reverse_base : z ? R.raw.biometricprompt_folded_base_topleft : R.raw.biometricprompt_portrait_base_topleft;
    }
}

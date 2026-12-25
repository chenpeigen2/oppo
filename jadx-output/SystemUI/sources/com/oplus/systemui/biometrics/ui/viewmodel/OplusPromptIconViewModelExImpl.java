package com.oplus.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.biometrics.ui.viewmodel.OplusPromptIconViewModelEx;
import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import com.android.systemui.display.shared.model.DisplayRotation;
import com.oplus.util.OplusDarkModeUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPromptIconViewModelExImpl extends OplusPromptIconViewModelEx {
    private final Context context;

    public OplusPromptIconViewModelExImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.OplusPromptIconViewModelEx
    public int getCoexIconViewAsset(PromptAuthState promptAuthState, boolean z, boolean z2, boolean z3, boolean z4) {
        return -1;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.OplusPromptIconViewModelEx
    public int getFaceIconViewAsset(PromptAuthState promptAuthState, boolean z, boolean z2, boolean z3, boolean z4) {
        if (z) {
            return OplusDarkModeUtil.isNightMode(this.context) ? R.drawable.oplus_biometric_face_white_pending : R.drawable.oplus_biometric_face_black_pending;
        }
        return -1;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.OplusPromptIconViewModelEx
    public final int getFingerprintIconViewAsset(boolean z, boolean z2, boolean z3, boolean z4) {
        return -1;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.OplusPromptIconViewModelEx
    public int getSfpsIconViewAsset(DisplayRotation displayRotation, boolean z, boolean z2, PromptAuthState promptAuthState, boolean z3, boolean z4) {
        if (z3) {
            return OplusDarkModeUtil.isNightMode(this.context) ? R.raw.oplus_biometricprompt_rear_landscape_base_black : R.raw.oplus_biometricprompt_rear_landscape_base;
        }
        return -1;
    }
}

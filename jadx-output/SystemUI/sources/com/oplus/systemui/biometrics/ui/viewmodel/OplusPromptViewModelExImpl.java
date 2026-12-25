package com.oplus.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.viewmodel.OplusPromptViewModelEx;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPromptViewModelExImpl extends OplusPromptViewModelEx {
    private final Context context;

    public OplusPromptViewModelExImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.OplusPromptViewModelEx
    public int getCredentialKindText(PromptKind promptKind) {
        return (Intrinsics.areEqual(promptKind, PromptKind.Pin.INSTANCE) || Intrinsics.areEqual(promptKind, PromptKind.Password.INSTANCE) || !Intrinsics.areEqual(promptKind, PromptKind.Pattern.INSTANCE)) ? R.string.oplus_biometric_auth_dialog_use_password : R.string.oplus_biometric_auth_dialog_use_pattern;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.OplusPromptViewModelEx
    public int getFallbackText() {
        return R.string.oplus_biometric_dialog_fallback_button;
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.OplusPromptViewModelEx
    public int getPanelMaxWidth() {
        return R.dimen.oplus_biometric_prompt_panel_max_width;
    }
}

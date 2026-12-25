package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.biometrics.shared.model.PromptKind;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusPromptViewModelEx {
    public int getCredentialKindText(PromptKind promptKind) {
        return Intrinsics.areEqual(promptKind, PromptKind.Pin.INSTANCE) ? R.string.biometric_dialog_use_pin : (!Intrinsics.areEqual(promptKind, PromptKind.Password.INSTANCE) && Intrinsics.areEqual(promptKind, PromptKind.Pattern.INSTANCE)) ? R.string.biometric_dialog_use_pattern : R.string.biometric_dialog_use_password;
    }

    public int getFallbackText() {
        return R.string.biometric_dialog_fallback_button;
    }

    public int getPanelMaxWidth() {
        return R.dimen.biometric_prompt_panel_max_width;
    }
}

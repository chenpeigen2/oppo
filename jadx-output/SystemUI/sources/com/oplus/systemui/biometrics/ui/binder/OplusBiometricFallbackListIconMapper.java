package com.oplus.systemui.biometrics.ui.binder;

import com.android.systemui.R;
import com.android.systemui.biometrics.shared.model.IconType;
import com.android.systemui.biometrics.shared.model.PromptKind;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricFallbackListIconMapper {
    public static final OplusBiometricFallbackListIconMapper INSTANCE = new OplusBiometricFallbackListIconMapper();

    public final int forCredentialKind(PromptKind promptKind) {
        return (Intrinsics.areEqual(promptKind, PromptKind.Pin.INSTANCE) || Intrinsics.areEqual(promptKind, PromptKind.Password.INSTANCE) || !Intrinsics.areEqual(promptKind, PromptKind.Pattern.INSTANCE)) ? R.drawable.oplus_biometric_prompt_fallback_icon_password : R.drawable.oplus_biometric_prompt_fallback_icon_pattern;
    }

    public final int forFallbackOption(IconType iconType) {
        switch (iconType.ordinal()) {
            case 0:
                return R.drawable.oplus_biometric_prompt_fallback_icon_password;
            case 1:
                return R.drawable.oplus_biometric_prompt_fallback_icon_qrcode;
            case 2:
                return R.drawable.oplus_biometric_prompt_fallback_icon_account;
            case 3:
                return R.drawable.oplus_biometric_prompt_fallback_icon_generic;
            case 4:
                return R.drawable.oplus_biometric_prompt_fallback_icon_settings;
            case 5:
                return R.drawable.oplus_biometric_prompt_fallback_icon_reset;
            case 6:
                return R.drawable.oplus_biometric_prompt_fallback_icon_message;
            case 7:
                return R.drawable.oplus_biometric_prompt_fallback_icon_supervised;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0;
        }
    }
}

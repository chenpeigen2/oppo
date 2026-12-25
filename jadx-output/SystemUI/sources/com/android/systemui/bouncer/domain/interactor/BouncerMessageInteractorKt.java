package com.android.systemui.bouncer.domain.interactor;

import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.R;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.bouncer.shared.model.Message;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BouncerMessageInteractorKt {
    private static final String REBOOT_MAINLINE_UPDATE = "reboot,mainline_update";
    private static final String SYS_BOOT_REASON_PROP = "sys.boot.reason.last";
    private static final String TAG = "BouncerMessageInteractor";

    public static final BouncerMessageModel defaultMessage(KeyguardSecurityModel.SecurityMode securityMode, String str, boolean z, boolean z2, boolean z3) {
        if (z3 && str != null) {
            return new BouncerMessageModel(new Message(null, Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), null, 13), new Message(str, null, null, 14));
        }
        Message message = toMessage(BouncerMessageStrings.INSTANCE.defaultMessage(toAuthModel(securityMode), z, z2, false)).getMessage();
        return new BouncerMessageModel(new Message(null, message != null ? message.getMessageResId() : null, null, 13), new Message(str, null, null, 14));
    }

    public static final AuthenticationMethodModel toAuthModel(KeyguardSecurityModel.SecurityMode securityMode) {
        switch (securityMode.ordinal()) {
            case 0:
                return AuthenticationMethodModel.None.INSTANCE;
            case 1:
                return AuthenticationMethodModel.None.INSTANCE;
            case 2:
                return AuthenticationMethodModel.Pattern.INSTANCE;
            case 3:
                return AuthenticationMethodModel.Password.INSTANCE;
            case 4:
                return AuthenticationMethodModel.Pin.INSTANCE;
            case 5:
                return AuthenticationMethodModel.Sim.INSTANCE;
            case 6:
                return AuthenticationMethodModel.Sim.INSTANCE;
            case 7:
                return AuthenticationMethodModel.Pin.INSTANCE;
            case 8:
                return AuthenticationMethodModel.Pin.INSTANCE;
            case 9:
                return AuthenticationMethodModel.None.INSTANCE;
            case 10:
                return AuthenticationMethodModel.None.INSTANCE;
            case 11:
                return AuthenticationMethodModel.Biometric.INSTANCE;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    public static final BouncerMessageModel toMessage(Pair pair) {
        return new BouncerMessageModel(new Message(null, (Integer) pair.getFirst(), null, 13), new Message(null, (Integer) pair.getSecond(), null, 13));
    }
}
